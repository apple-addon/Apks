package mc;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import ni.C20883a;
import p149Gj.C1708A;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4124r0;
import p296O2.AbstractC4310e;
import p389Sb.C6166w1;
import p424U5.C6654o;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p520Z2.AbstractC8116f0;
import p520Z2.C8124i;
import p520Z2.C8128j0;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p950x9.C25000a2;

/* JADX INFO: renamed from: mc.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC20633h {

    /* JADX INFO: renamed from: a */
    public final C6877d f67023a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f67024b;

    public AbstractC20633h() {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        this.f67023a = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b).plus(new a(InterfaceC4046D.a.f13735a)));
        this.f67024b = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: g */
    public static void m27189g(AbstractC20633h abstractC20633h, int[] iArr) {
        abstractC20633h.getClass();
        if (iArr.length == 0) {
            return;
        }
        AtomicInteger atomicInteger = new AtomicInteger(iArr.length);
        for (int i10 : iArr) {
            C6166w1 c6166w1 = new C6166w1(atomicInteger, 11);
            ConcurrentHashMap concurrentHashMap = abstractC20633h.f67024b;
            InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) concurrentHashMap.get(Integer.valueOf(i10));
            if (interfaceC4124r0 != null) {
                interfaceC4124r0.mo6132a(null);
            }
            C4059J0 c4059j0M6221c = C4101g.m6221c(abstractC20633h.f67023a, null, null, new C20629d(i10, abstractC20633h, c6166w1, null), 3);
            concurrentHashMap.put(Integer.valueOf(i10), c4059j0M6221c);
            c4059j0M6221c.mo6129G(new C6654o(i10, 1, abstractC20633h));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Serializable m27190a(int i10, AbstractC18775c abstractC18775c) throws Exception {
        C20627b c20627b;
        if (abstractC18775c instanceof C20627b) {
            c20627b = (C20627b) abstractC18775c;
            int i11 = c20627b.f66998d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c20627b.f66998d = i11 - Integer.MIN_VALUE;
            } else {
                c20627b = new C20627b(this, abstractC18775c);
            }
        } else {
            c20627b = new C20627b(this, abstractC18775c);
        }
        Object objM27450g = c20627b.f66996b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c20627b.f66998d;
        try {
            if (i12 == 0) {
                C8541r.m11034b(objM27450g);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                C8124i c8124iM10650c = new C8128j0(contextM15193a).m10650c(i10);
                c20627b.f66995a = this;
                c20627b.f66998d = 1;
                objM27450g = C20883a.m27450g(contextM15193a, c8124iM10650c, c20627b);
                if (objM27450g == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c20627b.f66995a;
                C8541r.m11034b(objM27450g);
            }
            return C25000a2.m31158a((String) ((AbstractC4310e) objM27450g).mo6534c(this.mo27192c()));
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            getClass();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m27191b(int i10, AbstractC18775c abstractC18775c) throws Exception {
        C20628c c20628c;
        if (abstractC18775c instanceof C20628c) {
            c20628c = (C20628c) abstractC18775c;
            int i11 = c20628c.f67002d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c20628c.f67002d = i11 - Integer.MIN_VALUE;
            } else {
                c20628c = new C20628c(this, abstractC18775c);
            }
        } else {
            c20628c = new C20628c(this, abstractC18775c);
        }
        Object objM27450g = c20628c.f67000b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c20628c.f67002d;
        try {
            if (i12 == 0) {
                C8541r.m11034b(objM27450g);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                C8124i c8124iM10650c = new C8128j0(contextM15193a).m10650c(i10);
                c20628c.f66999a = this;
                c20628c.f67002d = 1;
                objM27450g = C20883a.m27450g(contextM15193a, c8124iM10650c, c20628c);
                if (objM27450g == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c20628c.f66999a;
                C8541r.m11034b(objM27450g);
            }
            String str = (String) ((AbstractC4310e) objM27450g).mo6534c(this.mo27193d());
            if (str == null || C1708A.m2860Q(str)) {
                return null;
            }
            return str;
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            getClass();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract AbstractC4310e.a<String> mo27192c();

    /* JADX INFO: renamed from: d */
    public abstract AbstractC4310e.a<String> mo27193d();

    /* JADX INFO: renamed from: e */
    public abstract AbstractC8116f0 mo27194e();

    /* JADX INFO: renamed from: f */
    public abstract Object mo27195f(String str, C20629d c20629d);

    /* JADX INFO: renamed from: h */
    public abstract String mo27196h(int i10);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (p292Nj.C4101g.m6224f(r10, r11, r0) == r1) goto L31;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m27197i(int i10, String str, MediaEntity mediaEntity, AbstractC18775c abstractC18775c) throws Exception {
        C20630e c20630e;
        C8124i c8124iM10650c;
        Context context;
        if (abstractC18775c instanceof C20630e) {
            c20630e = (C20630e) abstractC18775c;
            int i11 = c20630e.f67014g;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c20630e.f67014g = i11 - Integer.MIN_VALUE;
            } else {
                c20630e = new C20630e(this, abstractC18775c);
            }
        } else {
            c20630e = new C20630e(this, abstractC18775c);
        }
        Object obj = c20630e.f67012e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c20630e.f67014g;
        try {
            if (i12 == 0) {
                C8541r.m11034b(obj);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                c8124iM10650c = new C8128j0(contextM15193a).m10650c(i10);
                C20631f c20631f = new C20631f(str, mediaEntity, this, null);
                c20630e.f67008a = this;
                c20630e.f67009b = contextM15193a;
                c20630e.f67010c = c8124iM10650c;
                c20630e.f67011d = i10;
                c20630e.f67014g = 1;
                if (C20883a.m27455l(contextM15193a, c8124iM10650c, c20631f, c20630e) != enumC18475a) {
                    context = contextM15193a;
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                i10 = c20630e.f67011d;
                C8124i c8124i = c20630e.f67010c;
                context = c20630e.f67009b;
                AbstractC20633h abstractC20633h = c20630e.f67008a;
                try {
                    C8541r.m11034b(obj);
                    c8124iM10650c = c8124i;
                    this = abstractC20633h;
                } catch (Exception e10) {
                    e = e10;
                    this = abstractC20633h;
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    this.getClass();
                }
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC20633h abstractC20633h2 = c20630e.f67008a;
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            C7858c c7858c = C4087Y.f13770a;
            C20632g c20632g = new C20632g(this, context, c8124iM10650c, null);
            c20630e.f67008a = this;
            c20630e.f67009b = null;
            c20630e.f67010c = null;
            c20630e.f67011d = i10;
            c20630e.f67014g = 2;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: mc.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
        }
    }
}
