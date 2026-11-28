package W9;

import Nj.C1699g;
import Nj.G;
import Nj.J0;
import Nj.Y;
import Xj.c;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FastPlaybackCache f24827a = FastPlaybackCache.INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static J0 f24828b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.player.fastplayback.FastPlaybackController$loadMiniSinfsForContainer$1", f = "FastPlaybackController.kt", l = {38, 41}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f24830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f24831c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f24831c = mediaEntity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f24831c, continuation);
            aVar.f24830b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0129 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x012f  */
        /* JADX WARN: Code duplicated, block: B:60:0x0140  */
        /* JADX WARN: Code duplicated, block: B:90:0x0185 A[EDGE_INSN: B:90:0x0185->B:73:0x0185 BREAK  A[LOOP:2: B:56:0x0129->B:96:0x0129], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0159 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x015f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x0175 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x016d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x0165 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x0129 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:98:0x0129 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x0191, code lost:
        
            if (W9.b.a(r3, r1, r6, r19) == r2) goto L75;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 413
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: W9.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ca A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e2 A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0104 A[Catch: Exception -> 0x0197, LOOP:3: B:45:0x00fe->B:47:0x0104, LOOP_END, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x012a A[Catch: Exception -> 0x0197, LOOP:4: B:49:0x0124->B:51:0x012a, LOOP_END, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0150  */
    /* JADX WARN: Code duplicated, block: B:59:0x0161 A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x017c A[Catch: Exception -> 0x0197, LOOP:1: B:63:0x0176->B:65:0x017c, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x0197, blocks: (B:12:0x002d, B:56:0x0152, B:57:0x015b, B:59:0x0161, B:62:0x016e, B:63:0x0176, B:65:0x017c, B:38:0x00c4, B:40:0x00ca, B:42:0x00dc, B:44:0x00e2, B:45:0x00fe, B:47:0x0104, B:48:0x0112, B:49:0x0124, B:51:0x012a, B:52:0x013d, B:20:0x0046, B:21:0x0053, B:23:0x0059, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:29:0x0087, B:31:0x0092, B:32:0x009f, B:34:0x00ac, B:35:0x00b9, B:37:0x00bc), top: B:72:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0150 -> B:56:0x0152). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(Nj.G r12, java.util.HashMap r13, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r14, p150gi.c r15) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W9.b.a(Nj.G, java.util.HashMap, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata, gi.c):java.lang.Object");
    }

    public static void b(G g10, MediaEntity mediaEntity) {
        J0 j10 = f24828b;
        if (j10 != null) {
            j10.a(null);
        }
        c cVar = Y.f13596a;
        f24828b = C1699g.c(g10, Xj.b.f26480b, null, new a(mediaEntity, null), 2);
    }
}
