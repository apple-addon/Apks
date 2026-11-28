package p036bc;

import Gj.A;
import android.content.res.Resources;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final List<String> f35687K;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p140g8.a f35688A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final p140g8.a f35689B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final p140g8.a f35690C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final p140g8.a f35691D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final p140g8.a f35692E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final p140g8.a f35693F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final p140g8.a f35694G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p140g8.a f35695H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final p140g8.a f35696I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final p140g8.a f35697J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p140g8.a f35698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p140g8.a f35699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p140g8.a f35700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p140g8.a f35701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p140g8.a f35702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p140g8.a f35703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p140g8.a f35704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p140g8.a f35705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p140g8.a f35706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p140g8.a f35707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p140g8.a f35708k;
    public final p140g8.a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p140g8.a f35709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p140g8.a f35710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p140g8.a f35711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p140g8.a f35712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p140g8.a f35713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p140g8.a f35714r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p140g8.a f35715s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p140g8.a f35716t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p140g8.a f35717u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p140g8.a f35718v;
    public final p140g8.a w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p140g8.a f35719x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p140g8.a f35720y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final p140g8.a f35721z;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final String a(a aVar, int i10) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            try {
                String resourceName = AppleMusicApplication.a.a().getResources().getResourceName(i10);
                l.f(resourceName, "getResourceName(...)");
                return "file:///android_res/" + A.d0(':', resourceName, resourceName) + ".ttf";
            } catch (Resources.NotFoundException unused) {
                List<String> list = g.f35687K;
                return null;
            }
        }
    }

    static {
        a aVar = new a();
        f35687K = n.P(new String[]{a.a(aVar, R.font.sf_pro_android_ui), a.a(aVar, R.font.sf_pro_rounded_android_ui), a.a(aVar, R.font.sf_arabic), a.a(aVar, R.font.sf_arabic_rounded), a.a(aVar, R.font.sf_armenian), a.a(aVar, R.font.sf_armenian_rounded), a.a(aVar, R.font.sf_georgian), a.a(aVar, R.font.sf_georgian_rounded), a.a(aVar, R.font.sf_hebrew), a.a(aVar, R.font.sf_hebrew_rounded)});
    }

    public g(p140g8.a aVar, p140g8.a aVar2, p140g8.a aVar3, p140g8.a aVar4, p140g8.a aVar5, p140g8.a aVar6, p140g8.a aVar7, p140g8.a aVar8, p140g8.a aVar9, p140g8.a aVar10, p140g8.a aVar11, p140g8.a aVar12, p140g8.a aVar13, p140g8.a aVar14, p140g8.a aVar15, p140g8.a aVar16, p140g8.a aVar17, p140g8.a aVar18, p140g8.a aVar19, p140g8.a aVar20, p140g8.a aVar21, p140g8.a aVar22, p140g8.a aVar23, p140g8.a aVar24, p140g8.a aVar25, p140g8.a aVar26, p140g8.a aVar27, p140g8.a aVar28, p140g8.a aVar29, p140g8.a aVar30, p140g8.a aVar31, p140g8.a aVar32, p140g8.a aVar33, p140g8.a aVar34, p140g8.a aVar35, p140g8.a aVar36, p140g8.a aVar37, p140g8.a aVar38, p140g8.a aVar39) {
        this.f35698a = aVar;
        this.f35699b = aVar2;
        this.f35700c = aVar3;
        this.f35701d = aVar4;
        this.f35702e = aVar5;
        this.f35703f = aVar6;
        this.f35704g = aVar7;
        this.f35705h = aVar9;
        this.f35706i = aVar10;
        this.f35707j = aVar11;
        this.f35708k = aVar12;
        this.l = aVar13;
        this.f35709m = aVar15;
        this.f35710n = aVar16;
        this.f35711o = aVar17;
        this.f35712p = aVar18;
        this.f35713q = aVar19;
        this.f35714r = aVar20;
        this.f35715s = aVar21;
        this.f35716t = aVar22;
        this.f35717u = aVar23;
        this.f35718v = aVar24;
        this.w = aVar25;
        this.f35719x = aVar26;
        this.f35720y = aVar27;
        this.f35721z = aVar28;
        this.f35688A = aVar29;
        this.f35689B = aVar30;
        this.f35690C = aVar31;
        this.f35691D = aVar33;
        this.f35692E = aVar34;
        this.f35693F = aVar35;
        this.f35694G = aVar36;
        this.f35695H = aVar37;
        this.f35696I = aVar38;
        this.f35697J = aVar39;
    }
}
