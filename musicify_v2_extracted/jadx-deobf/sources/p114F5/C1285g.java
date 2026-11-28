package p114F5;

import ai.C8537n;
import bi.C10075n;
import de.AbstractC18125f;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: F5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1285g<T> extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final T f3902b;

    /* JADX INFO: renamed from: c */
    public final String f3903c;

    /* JADX INFO: renamed from: d */
    public final String f3904d;

    /* JADX INFO: renamed from: e */
    public final C1279a f3905e;

    /* JADX INFO: renamed from: f */
    public final EnumC1287i f3906f;

    /* JADX INFO: renamed from: g */
    public final C1290l f3907g;

    /* JADX INFO: renamed from: F5.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3908a;

        static {
            int[] iArr = new int[EnumC1287i.values().length];
            try {
                iArr[EnumC1287i.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1287i.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1287i.QUIET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3908a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1285g(T value, String tag, String str, C1279a logger, EnumC1287i verificationMode) {
        super(2);
        C19981l.m26525g(value, "value");
        C19981l.m26525g(tag, "tag");
        C19981l.m26525g(logger, "logger");
        C19981l.m26525g(verificationMode, "verificationMode");
        this.f3902b = value;
        this.f3903c = tag;
        this.f3904d = str;
        this.f3905e = logger;
        this.f3906f = verificationMode;
        String message = AbstractC18125f.m24102I0(value, str);
        C19981l.m26525g(message, "message");
        C1290l c1290l = new C1290l(message);
        StackTraceElement[] stackTrace = c1290l.getStackTrace();
        C19981l.m26524f(stackTrace, "getStackTrace(...)");
        c1290l.setStackTrace((StackTraceElement[]) C10075n.m14355O(2, stackTrace).toArray(new StackTraceElement[0]));
        this.f3907g = c1290l;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: F0 */
    public final T mo2244F0() throws C1290l {
        int i10 = a.f3908a[this.f3906f.ordinal()];
        if (i10 == 1) {
            throw this.f3907g;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return null;
            }
            throw new C8537n();
        }
        String message = AbstractC18125f.m24102I0(this.f3902b, this.f3904d);
        C1279a c1279a = this.f3905e;
        String tag = this.f3903c;
        c1279a.getClass();
        C19981l.m26525g(tag, "tag");
        C19981l.m26525g(message, "message");
        return null;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: b1 */
    public final AbstractC18125f mo2245b1(String str, InterfaceC21233l<? super T, Boolean> interfaceC21233l) {
        return this;
    }
}
