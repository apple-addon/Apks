package mc;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import ni.C20883a;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p296O2.AbstractC4310e;
import p347Qb.C4777a;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p520Z2.AbstractC8116f0;
import p520Z2.C8124i;
import p520Z2.C8128j0;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: mc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC20638m {

    /* JADX INFO: renamed from: a */
    public final C6877d f67048a;

    /* JADX INFO: renamed from: b */
    public C4059J0 f67049b;

    public AbstractC20638m() {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        this.f67048a = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b).plus(new a(InterfaceC4046D.a.f13735a)));
    }

    /* JADX INFO: renamed from: g */
    public static void m27198g(AbstractC20638m abstractC20638m, Context context, int[] iArr, int i10) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        if ((i10 & 2) != 0) {
            iArr = null;
        }
        boolean z10 = (i10 & 4) == 0;
        abstractC20638m.getClass();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            context = AppleMusicApplication.C10541a.m15193a();
        }
        if (iArr == null || iArr.length == 0) {
            C20618O c20618o = C20618O.f66915a;
            Class<?> clsMo27200b = abstractC20638m.mo27200b();
            c20618o.getClass();
            iArr = C20618O.m27175d(context, clsMo27200b);
            if (iArr == null) {
                iArr = new int[0];
            }
        }
        if (iArr.length == 0) {
            return;
        }
        if (abstractC20638m.mo27201c()) {
            C20618O.f66915a.getClass();
            C4777a.f15977a.getClass();
            if (!C4777a.m7054h()) {
                return;
            }
        }
        C4059J0 c4059j0 = abstractC20638m.f67049b;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        abstractC20638m.f67049b = C4101g.m6221c(abstractC20638m.f67048a, null, null, new C20634i(abstractC20638m, z10, iArr, null), 3);
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC4310e.a<String> mo27199a();

    /* JADX INFO: renamed from: b */
    public abstract Class<?> mo27200b();

    /* JADX INFO: renamed from: c */
    public boolean mo27201c() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo27202d();

    /* JADX INFO: renamed from: e */
    public abstract AbstractC8116f0 mo27203e();

    /* JADX INFO: renamed from: f */
    public abstract Object mo27204f(boolean z10, C20634i c20634i);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
    
        if (p292Nj.C4101g.m6224f(r10, r4, r0) == r1) goto L31;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m27205h(int i10, AbstractC18775c abstractC18775c, List list) throws Exception {
        C20635j c20635j;
        C8124i c8124iM10650c;
        Context context;
        if (abstractC18775c instanceof C20635j) {
            c20635j = (C20635j) abstractC18775c;
            int i11 = c20635j.f67040g;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c20635j.f67040g = i11 - Integer.MIN_VALUE;
            } else {
                c20635j = new C20635j(this, abstractC18775c);
            }
        } else {
            c20635j = new C20635j(this, abstractC18775c);
        }
        Object obj = c20635j.f67038e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c20635j.f67040g;
        try {
            if (i12 == 0) {
                C8541r.m11034b(obj);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                c8124iM10650c = new C8128j0(contextM15193a).m10650c(i10);
                C20636k c20636k = new C20636k(this, list, null);
                c20635j.f67034a = this;
                c20635j.f67035b = contextM15193a;
                c20635j.f67036c = c8124iM10650c;
                c20635j.f67037d = i10;
                c20635j.f67040g = 1;
                if (C20883a.m27455l(contextM15193a, c8124iM10650c, c20636k, c20635j) != enumC18475a) {
                    context = contextM15193a;
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                i10 = c20635j.f67037d;
                C8124i c8124i = c20635j.f67036c;
                context = c20635j.f67035b;
                AbstractC20638m abstractC20638m = c20635j.f67034a;
                try {
                    C8541r.m11034b(obj);
                    c8124iM10650c = c8124i;
                    this = abstractC20638m;
                } catch (Exception e10) {
                    e = e10;
                    this = abstractC20638m;
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    this.getClass();
                }
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC20638m abstractC20638m2 = c20635j.f67034a;
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            C7858c c7858c = C4087Y.f13770a;
            C20637l c20637l = new C20637l(this, context, c8124iM10650c, null);
            c20635j.f67034a = this;
            c20635j.f67035b = null;
            c20635j.f67036c = null;
            c20635j.f67037d = i10;
            c20635j.f67040g = 2;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: mc.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
        }
    }
}
