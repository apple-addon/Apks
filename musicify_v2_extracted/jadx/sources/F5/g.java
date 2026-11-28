package F5;

import p042bi.n;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g<T> extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f3889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F5.a f3892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f3893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f3894g;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3895a;

        static {
            int[] iArr = new int[i.values().length];
            try {
                iArr[i.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i.QUIET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3895a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(T value, String tag, String str, F5.a logger, i verificationMode) {
        super(2);
        kotlin.jvm.internal.l.g(value, "value");
        kotlin.jvm.internal.l.g(tag, "tag");
        kotlin.jvm.internal.l.g(logger, "logger");
        kotlin.jvm.internal.l.g(verificationMode, "verificationMode");
        this.f3889b = value;
        this.f3890c = tag;
        this.f3891d = str;
        this.f3892e = logger;
        this.f3893f = verificationMode;
        String message = AbstractC4927f.I0(value, str);
        kotlin.jvm.internal.l.g(message, "message");
        l lVar = new l(message);
        StackTraceElement[] stackTrace = lVar.getStackTrace();
        kotlin.jvm.internal.l.f(stackTrace, "getStackTrace(...)");
        lVar.setStackTrace((StackTraceElement[]) n.O(2, stackTrace).toArray(new StackTraceElement[0]));
        this.f3894g = lVar;
    }

    @Override // p082de.AbstractC4927f
    public final T F0() throws l {
        int i10 = a.f3895a[this.f3893f.ordinal()];
        if (i10 == 1) {
            throw this.f3894g;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return null;
            }
            throw new p020ai.n();
        }
        String message = AbstractC4927f.I0(this.f3889b, this.f3891d);
        F5.a aVar = this.f3892e;
        String tag = this.f3890c;
        aVar.getClass();
        kotlin.jvm.internal.l.g(tag, "tag");
        kotlin.jvm.internal.l.g(message, "message");
        return null;
    }

    @Override // p082de.AbstractC4927f
    public final AbstractC4927f b1(String str, p308oi.l<? super T, Boolean> lVar) {
        return this;
    }
}
