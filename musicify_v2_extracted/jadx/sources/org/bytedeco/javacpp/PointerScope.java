package org.bytedeco.javacpp;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class PointerScope implements AutoCloseable {
    private static final Logger logger = Logger.create(PointerScope.class);
    static final ThreadLocal<Deque<PointerScope>> scopeStack = new ThreadLocal<Deque<PointerScope>>() { // from class: org.bytedeco.javacpp.PointerScope.1
        @Override // java.lang.ThreadLocal
        public Deque<PointerScope> initialValue() {
            return new ArrayDeque();
        }
    };
    boolean extend;
    Class<? extends Pointer>[] forClasses;
    Deque<Pointer> pointerStack;

    public PointerScope() {
        this(null);
    }

    public static PointerScope getInnerScope() {
        return scopeStack.get().peek();
    }

    public static Iterator<PointerScope> getScopeIterator() {
        return scopeStack.get().iterator();
    }

    public PointerScope attach(Pointer pointer) {
        Logger logger2 = logger;
        if (logger2.isDebugEnabled()) {
            logger2.debug("Attaching " + pointer + " to " + this);
        }
        Class<? extends Pointer>[] clsArr = this.forClasses;
        if (clsArr != null && clsArr.length > 0) {
            for (Class<? extends Pointer> cls : clsArr) {
                if (cls == null || !cls.isInstance(pointer)) {
                }
            }
            throw new IllegalArgumentException(pointer + " is not an instance of a class in forClasses: " + Arrays.toString(this.forClasses));
        }
        this.pointerStack.push(pointer);
        pointer.retainReference();
        return this;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Logger logger2 = logger;
        if (logger2.isDebugEnabled()) {
            logger2.debug("Closing " + this);
        }
        if (this.extend) {
            this.extend = false;
        } else {
            while (this.pointerStack.size() > 0) {
                this.pointerStack.pop().releaseReference();
            }
        }
        scopeStack.get().remove(this);
    }

    public void deallocate() {
        Logger logger2 = logger;
        if (logger2.isDebugEnabled()) {
            logger2.debug("Deallocating " + this);
        }
        while (this.pointerStack.size() > 0) {
            this.pointerStack.pop().deallocate();
        }
    }

    public PointerScope detach(Pointer pointer) {
        Logger logger2 = logger;
        if (logger2.isDebugEnabled()) {
            logger2.debug("Detaching " + pointer + " from " + this);
        }
        this.pointerStack.remove(pointer);
        pointer.releaseReference();
        return this;
    }

    public PointerScope extend() {
        Logger logger2 = logger;
        if (logger2.isDebugEnabled()) {
            logger2.debug("Extending " + this);
        }
        this.extend = true;
        return this;
    }

    public Class<? extends Pointer>[] forClasses() {
        return this.forClasses;
    }

    public PointerScope(Class<? extends Pointer>... clsArr) {
        this.pointerStack = new ArrayDeque();
        this.forClasses = null;
        this.extend = false;
        Logger logger2 = logger;
        if (logger2.isDebugEnabled()) {
            logger2.debug("Opening " + this);
        }
        this.forClasses = clsArr;
        scopeStack.get().push(this);
    }
}
