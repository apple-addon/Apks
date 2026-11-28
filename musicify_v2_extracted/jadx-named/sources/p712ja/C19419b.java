package p712ja;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p296O2.AbstractC4310e;
import p296O2.C4313h;

/* JADX INFO: renamed from: ja.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19419b {

    /* JADX INFO: renamed from: a */
    public static final C19419b f62274a = new C19419b();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Integer> f62275b = C4313h.m6543b("key_age_signal_age_lower");

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<Integer> f62276c = C4313h.m6543b("key_age_signal_age_upper");

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<String> f62277d = C4313h.m6545d("key_age_signal_install_id");

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Integer> f62278e = C4313h.m6543b("key_age_signal_signal_result");

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<Integer> f62279f = C4313h.m6543b("key_age_signal_status");

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<Integer> f62280g = C4313h.m6543b("key_age_signal_significant_change_status");

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<Integer> f62281h = C4313h.m6543b("key_age_signal_age_range_source");

    static {
        C4313h.m6542a("is_age_verification_enabled");
    }

    /* JADX INFO: renamed from: a */
    public static C19374E0 m25773a() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ca, code lost:
    
        if (r10.m25682g(p712ja.C19419b.f62280g, r2, r0) == r1) goto L50;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m25774b(AbstractC18775c abstractC18775c) {
        C19416a c19416a;
        C19419b c19419b;
        Integer num;
        int iIntValue;
        C19374E0 c19374e0M25773a;
        Integer num2;
        int i10;
        if (abstractC18775c instanceof C19416a) {
            c19416a = (C19416a) abstractC18775c;
            int i11 = c19416a.f62220e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19416a.f62220e = i11 - Integer.MIN_VALUE;
            } else {
                c19416a = new C19416a(this, abstractC18775c);
            }
        } else {
            c19416a = new C19416a(this, abstractC18775c);
        }
        Object objM25681f = c19416a.f62218c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c19416a.f62220e;
        AbstractC4310e.a<Integer> aVar = f62279f;
        int i13 = 1;
        int i14 = 2;
        if (i12 == 0) {
            C8541r.m11034b(objM25681f);
            C19374E0 c19374e0M25773a2 = m25773a();
            c19416a.f62216a = this;
            c19416a.f62220e = 1;
            objM25681f = c19374e0M25773a2.m25681f(aVar, c19416a);
            if (objM25681f != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i12 == 1) {
            this = c19416a.f62216a;
            C8541r.m11034b(objM25681f);
        } else {
            if (i12 == 2) {
                this = c19416a.f62216a;
                C8541r.m11034b(objM25681f);
                c19419b = this;
                num = (Integer) objM25681f;
                if (num != null) {
                    return Unit.f64582a;
                }
                iIntValue = num.intValue();
                if (iIntValue != 0 && iIntValue != 1 && iIntValue != 2 && iIntValue != 3 && iIntValue != 5) {
                    i13 = 0;
                }
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        i14 = 0;
                    } else {
                        i14 = 3;
                    }
                }
                c19419b.getClass();
                c19374e0M25773a = m25773a();
                num2 = new Integer(i13);
                c19416a.f62216a = c19419b;
                c19416a.f62217b = i14;
                c19416a.f62220e = 3;
                if (c19374e0M25773a.m25682g(aVar, num2, c19416a) != enumC18475a) {
                    i10 = i14;
                    c19419b.getClass();
                    C19374E0 c19374e0M25773a3 = m25773a();
                    Integer num3 = new Integer(i10);
                    c19416a.f62216a = null;
                    c19416a.f62220e = 4;
                }
                return enumC18475a;
            }
            if (i12 == 3) {
                i10 = c19416a.f62217b;
                c19419b = c19416a.f62216a;
                C8541r.m11034b(objM25681f);
                c19419b.getClass();
                C19374E0 c19374e0M25773a4 = m25773a();
                Integer num4 = new Integer(i10);
                c19416a.f62216a = null;
                c19416a.f62220e = 4;
            } else {
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM25681f);
            }
        }
        return Unit.f64582a;
        if (objM25681f != null) {
            return Unit.f64582a;
        }
        this.getClass();
        C19374E0 c19374e0M25773a5 = m25773a();
        c19416a.f62216a = this;
        c19416a.f62220e = 2;
        objM25681f = c19374e0M25773a5.m25681f(f62278e, c19416a);
        if (objM25681f != enumC18475a) {
            c19419b = this;
            num = (Integer) objM25681f;
            if (num != null) {
                return Unit.f64582a;
            }
            iIntValue = num.intValue();
            if (iIntValue != 0) {
                i13 = 0;
            }
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    i14 = 0;
                } else {
                    i14 = 3;
                }
            }
            c19419b.getClass();
            c19374e0M25773a = m25773a();
            num2 = new Integer(i13);
            c19416a.f62216a = c19419b;
            c19416a.f62217b = i14;
            c19416a.f62220e = 3;
            if (c19374e0M25773a.m25682g(aVar, num2, c19416a) != enumC18475a) {
                i10 = i14;
                c19419b.getClass();
                C19374E0 c19374e0M25773a6 = m25773a();
                Integer num5 = new Integer(i10);
                c19416a.f62216a = null;
                c19416a.f62220e = 4;
            }
        }
        return enumC18475a;
    }
}
