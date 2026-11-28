package N9;

import Gj.v;
import I.X0;
import J4.C1483x;
import Nj.C1699g;
import Nj.Q0;
import Nj.S0;
import android.net.Uri;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.navigation.deeplink.C3836e;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.G;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f13346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.apple.android.music.navigation.deeplink.j f13347b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p<Uri, ActivityC2871t, Unit> {
        @Override // p308oi.p
        public final Unit invoke(Uri uri, ActivityC2871t activityC2871t) {
            Float fP;
            Uri p8 = uri;
            ActivityC2871t p10 = activityC2871t;
            kotlin.jvm.internal.l.g(p8, "p0");
            kotlin.jvm.internal.l.g(p10, "p1");
            ((h) this.receiver).getClass();
            String lastPathSegment = p8.getLastPathSegment();
            if (lastPathSegment == null) {
                p8.toString();
                C3836e.f45607a.getClass();
                C3836e.d(p8, p10);
            } else {
                String queryParameter = p8.getQueryParameter("ts");
                C1699g.c(E.a.g(p10), null, null, new d(lastPathSegment, p10, p8, (queryParameter == null || (fP = v.p(queryParameter)) == null) ? -1 : p347qi.a.b(fP.floatValue() * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), null), 3);
            }
            return Unit.f62964a;
        }
    }

    static {
        h hVar = new h();
        f13346a = hVar;
        G.f62970a.b(h.class).i();
        f13347b = new com.apple.android.music.navigation.deeplink.j(new String[]{"/lyrics/{id}"}, null, R.id.action_album_compose, EnumC3570z.NEW, null, null, new N9.a(new X0(1), new a(2, hVar, h.class, "handleLyricsShareUri", "handleLyricsShareUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V", 0)), null, null, null, null, null, 4018);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (r0 == r2) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(N9.h r13, com.apple.android.music.model.CollectionItemView r14, int r15, androidx.fragment.app.ActivityC2871t r16, p150gi.c r17) {
        /*
            r0 = r17
            r13.getClass()
            boolean r1 = r0 instanceof N9.e
            if (r1 == 0) goto L18
            r1 = r0
            N9.e r1 = (N9.e) r1
            int r2 = r1.f13337f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f13337f = r2
            goto L1d
        L18:
            N9.e r1 = new N9.e
            r1.<init>(r13, r0)
        L1d:
            java.lang.Object r0 = r1.f13335d
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f13337f
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L45
            if (r3 == r5) goto L38
            if (r3 != r4) goto L30
            p020ai.r.b(r0)     // Catch: Nj.Q0 -> L7b
            goto L78
        L30:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L38:
            int r13 = r1.f13334c
            androidx.fragment.app.t r14 = r1.f13333b
            com.apple.android.music.model.CollectionItemView r3 = r1.f13332a
            p020ai.r.b(r0)
            r10 = r13
            r11 = r14
            r9 = r3
            goto L5d
        L45:
            p020ai.r.b(r0)
            r1.f13332a = r14
            r0 = r16
            r1.f13333b = r0
            r1.f13334c = r15
            r1.f13337f = r5
            java.lang.Object r13 = r13.b(r1)
            if (r13 != r2) goto L59
            goto L77
        L59:
            r9 = r14
            r10 = r15
            r11 = r0
            r0 = r13
        L5d:
            r8 = r0
            J4.x r8 = (J4.C1483x) r8
            if (r8 != 0) goto L63
            goto L7b
        L63:
            N9.g r7 = new N9.g     // Catch: Nj.Q0 -> L7b
            r12 = 0
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: Nj.Q0 -> L7b
            r1.f13332a = r6     // Catch: Nj.Q0 -> L7b
            r1.f13333b = r6     // Catch: Nj.Q0 -> L7b
            r1.f13337f = r4     // Catch: Nj.Q0 -> L7b
            r13 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r0 = Nj.S0.b(r13, r7, r1)     // Catch: Nj.Q0 -> L7b
            if (r0 != r2) goto L78
        L77:
            return r2
        L78:
            java.lang.String r0 = (java.lang.String) r0     // Catch: Nj.Q0 -> L7b
            return r0
        L7b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: N9.h.a(N9.h, com.apple.android.music.model.CollectionItemView, int, androidx.fragment.app.t, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(p150gi.c cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f13318c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f13318c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objB = bVar.f13316a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f13318c;
        try {
            if (i11 == 0) {
                r.b(objB);
                C1483x c1483x = p182ia.a.f59746f;
                if (c1483x != null) {
                    return c1483x;
                }
                c cVar2 = new c(2, null);
                bVar.f13318c = 1;
                objB = S0.b(3000L, cVar2, bVar);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objB);
            }
            return (C1483x) objB;
        } catch (Q0 unused) {
            return null;
        }
    }
}
