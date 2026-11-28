package org.bytedeco.javacpp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class PointerScope implements java.lang.AutoCloseable {
    private static final org.bytedeco.javacpp.tools.Logger logger = null;
    static final java.lang.ThreadLocal<java.util.Deque<org.bytedeco.javacpp.PointerScope>> scopeStack = null;
    boolean extend;
    java.lang.Class<? extends org.bytedeco.javacpp.Pointer>[] forClasses;
    java.util.Deque<org.bytedeco.javacpp.Pointer> pointerStack;


    static {
            java.lang.Class<org.bytedeco.javacpp.PointerScope> r0 = org.bytedeco.javacpp.PointerScope.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.PointerScope.logger = r0
            org.bytedeco.javacpp.PointerScope$1 r0 = new org.bytedeco.javacpp.PointerScope$1
            r0.<init>()
            org.bytedeco.javacpp.PointerScope.scopeStack = r0
            return
    }

    public PointerScope() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public PointerScope(java.lang.Class<? extends org.bytedeco.javacpp.Pointer>... r4) {
            r3 = this;
            r3.<init>()
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r3.pointerStack = r0
            r0 = 0
            r3.forClasses = r0
            r0 = 0
            r3.extend = r0
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.PointerScope.logger
            boolean r1 = r0.isDebugEnabled()
            if (r1 == 0) goto L29
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Opening "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L29:
            r3.forClasses = r4
            java.lang.ThreadLocal<java.util.Deque<org.bytedeco.javacpp.PointerScope>> r4 = org.bytedeco.javacpp.PointerScope.scopeStack
            java.lang.Object r4 = r4.get()
            java.util.Deque r4 = (java.util.Deque) r4
            r4.push(r3)
            return
    }

    public static org.bytedeco.javacpp.PointerScope getInnerScope() {
            java.lang.ThreadLocal<java.util.Deque<org.bytedeco.javacpp.PointerScope>> r0 = org.bytedeco.javacpp.PointerScope.scopeStack
            java.lang.Object r0 = r0.get()
            java.util.Deque r0 = (java.util.Deque) r0
            java.lang.Object r0 = r0.peek()
            org.bytedeco.javacpp.PointerScope r0 = (org.bytedeco.javacpp.PointerScope) r0
            return r0
    }

    public static java.util.Iterator<org.bytedeco.javacpp.PointerScope> getScopeIterator() {
            java.lang.ThreadLocal<java.util.Deque<org.bytedeco.javacpp.PointerScope>> r0 = org.bytedeco.javacpp.PointerScope.scopeStack
            java.lang.Object r0 = r0.get()
            java.util.Deque r0 = (java.util.Deque) r0
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public org.bytedeco.javacpp.PointerScope attach(org.bytedeco.javacpp.Pointer r5) {
            r4 = this;
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.PointerScope.logger
            boolean r1 = r0.isDebugEnabled()
            if (r1 == 0) goto L21
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attaching "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = " to "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L21:
            java.lang.Class<? extends org.bytedeco.javacpp.Pointer>[] r0 = r4.forClasses
            if (r0 == 0) goto L5a
            int r1 = r0.length
            if (r1 <= 0) goto L5a
            int r1 = r0.length
            r2 = 0
        L2a:
            if (r2 >= r1) goto L3a
            r3 = r0[r2]
            if (r3 == 0) goto L37
            boolean r3 = r3.isInstance(r5)
            if (r3 == 0) goto L37
            goto L5a
        L37:
            int r2 = r2 + 1
            goto L2a
        L3a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            java.lang.String r5 = " is not an instance of a class in forClasses: "
            r1.append(r5)
            java.lang.Class<? extends org.bytedeco.javacpp.Pointer>[] r4 = r4.forClasses
            java.lang.String r4 = java.util.Arrays.toString(r4)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        L5a:
            java.util.Deque<org.bytedeco.javacpp.Pointer> r0 = r4.pointerStack
            r0.push(r5)
            r5.retainReference()
            return r4
    }

    @Override // java.lang.AutoCloseable
    public void close() {
            r3 = this;
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.PointerScope.logger
            boolean r1 = r0.isDebugEnabled()
            if (r1 == 0) goto L19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Closing "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L19:
            boolean r0 = r3.extend
            if (r0 == 0) goto L21
            r0 = 0
            r3.extend = r0
            goto L35
        L21:
            java.util.Deque<org.bytedeco.javacpp.Pointer> r0 = r3.pointerStack
            int r0 = r0.size()
            if (r0 <= 0) goto L35
            java.util.Deque<org.bytedeco.javacpp.Pointer> r0 = r3.pointerStack
            java.lang.Object r0 = r0.pop()
            org.bytedeco.javacpp.Pointer r0 = (org.bytedeco.javacpp.Pointer) r0
            r0.releaseReference()
            goto L21
        L35:
            java.lang.ThreadLocal<java.util.Deque<org.bytedeco.javacpp.PointerScope>> r0 = org.bytedeco.javacpp.PointerScope.scopeStack
            java.lang.Object r0 = r0.get()
            java.util.Deque r0 = (java.util.Deque) r0
            r0.remove(r3)
            return
    }

    public void deallocate() {
            r3 = this;
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.PointerScope.logger
            boolean r1 = r0.isDebugEnabled()
            if (r1 == 0) goto L19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Deallocating "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L19:
            java.util.Deque<org.bytedeco.javacpp.Pointer> r0 = r3.pointerStack
            int r0 = r0.size()
            if (r0 <= 0) goto L2d
            java.util.Deque<org.bytedeco.javacpp.Pointer> r0 = r3.pointerStack
            java.lang.Object r0 = r0.pop()
            org.bytedeco.javacpp.Pointer r0 = (org.bytedeco.javacpp.Pointer) r0
            r0.deallocate()
            goto L19
        L2d:
            return
    }

    public org.bytedeco.javacpp.PointerScope detach(org.bytedeco.javacpp.Pointer r4) {
            r3 = this;
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.PointerScope.logger
            boolean r1 = r0.isDebugEnabled()
            if (r1 == 0) goto L21
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Detaching "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = " from "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L21:
            java.util.Deque<org.bytedeco.javacpp.Pointer> r0 = r3.pointerStack
            r0.remove(r4)
            r4.releaseReference()
            return r3
    }

    public org.bytedeco.javacpp.PointerScope extend() {
            r3 = this;
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.PointerScope.logger
            boolean r1 = r0.isDebugEnabled()
            if (r1 == 0) goto L19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Extending "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L19:
            r0 = 1
            r3.extend = r0
            return r3
    }

    public java.lang.Class<? extends org.bytedeco.javacpp.Pointer>[] forClasses() {
            r0 = this;
            java.lang.Class<? extends org.bytedeco.javacpp.Pointer>[] r0 = r0.forClasses
            return r0
    }
}
