package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.jvm.internal.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5259c implements p445vi.c, Serializable {
    public static final Object NO_RECEIVER = a.f62982a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient p445vi.c reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62982a = new a();

        private Object readResolve() throws ObjectStreamException {
            return f62982a;
        }
    }

    public AbstractC5259c() {
        this(NO_RECEIVER);
    }

    @Override // p445vi.c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p445vi.c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public p445vi.c compute() {
        p445vi.c cVar = this.reflected;
        if (cVar != null) {
            return cVar;
        }
        p445vi.c cVarComputeReflected = computeReflected();
        this.reflected = cVarComputeReflected;
        return cVarComputeReflected;
    }

    public abstract p445vi.c computeReflected();

    @Override // p445vi.b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // p445vi.c
    public String getName() {
        return this.name;
    }

    public p445vi.f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? G.f62970a.c(cls) : G.f62970a.b(cls);
    }

    @Override // p445vi.c
    public List<p445vi.k> getParameters() {
        return getReflected().getParameters();
    }

    public p445vi.c getReflected() {
        p445vi.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute;
        }
        throw new p287ni.c();
    }

    @Override // p445vi.c
    public p445vi.p getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p445vi.c
    public List<p445vi.q> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p445vi.c
    public p445vi.t getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p445vi.c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p445vi.c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p445vi.c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // p445vi.c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public AbstractC5259c(Object obj) {
        this(obj, null, null, null, false);
    }

    public AbstractC5259c(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}
