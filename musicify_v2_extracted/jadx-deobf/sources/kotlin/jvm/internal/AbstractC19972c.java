package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import ni.C20885c;
import vi.EnumC23831t;
import vi.InterfaceC23814c;
import vi.InterfaceC23817f;
import vi.InterfaceC23822k;
import vi.InterfaceC23827p;
import vi.InterfaceC23828q;

/* JADX INFO: renamed from: kotlin.jvm.internal.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19972c implements InterfaceC23814c, Serializable {
    public static final Object NO_RECEIVER = a.f64600a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC23814c reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: a */
        public static final a f64600a = new a();

        private Object readResolve() throws ObjectStreamException {
            return f64600a;
        }
    }

    public AbstractC19972c() {
        this(NO_RECEIVER);
    }

    @Override // vi.InterfaceC23814c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // vi.InterfaceC23814c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC23814c compute() {
        InterfaceC23814c interfaceC23814c = this.reflected;
        if (interfaceC23814c != null) {
            return interfaceC23814c;
        }
        InterfaceC23814c interfaceC23814cComputeReflected = computeReflected();
        this.reflected = interfaceC23814cComputeReflected;
        return interfaceC23814cComputeReflected;
    }

    public abstract InterfaceC23814c computeReflected();

    @Override // vi.InterfaceC23813b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // vi.InterfaceC23814c
    public String getName() {
        return this.name;
    }

    public InterfaceC23817f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? C19965G.f64588a.mo26495c(cls) : C19965G.f64588a.mo26494b(cls);
    }

    @Override // vi.InterfaceC23814c
    public List<InterfaceC23822k> getParameters() {
        return getReflected().getParameters();
    }

    public InterfaceC23814c getReflected() {
        InterfaceC23814c interfaceC23814cCompute = compute();
        if (interfaceC23814cCompute != this) {
            return interfaceC23814cCompute;
        }
        throw new C20885c();
    }

    @Override // vi.InterfaceC23814c
    public InterfaceC23827p getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // vi.InterfaceC23814c
    public List<InterfaceC23828q> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // vi.InterfaceC23814c
    public EnumC23831t getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // vi.InterfaceC23814c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // vi.InterfaceC23814c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // vi.InterfaceC23814c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // vi.InterfaceC23814c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public AbstractC19972c(Object obj) {
        this(obj, null, null, null, false);
    }

    public AbstractC19972c(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}
