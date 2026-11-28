package D8;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.lyrics.LyricsDownloader$downloadLyrics$1", f = "LyricsDownloader.kt", l = {67, 73, 79, 88, 91, 93, 101, 105}, m = "invokeSuspend")
public final class d extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f2765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f2766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, c cVar, String str, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f2765d = bVar;
        this.f2766e = cVar;
        this.f2767f = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.f2765d, this.f2766e, this.f2767f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x0103  */
    /* JADX WARN: Code duplicated, block: B:62:0x0145  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:8:0x0019, B:14:0x0026, B:63:0x0148, B:65:0x014c, B:68:0x0153, B:71:0x016b), top: B:82:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e A[EXC_TOP_SPLITTER, PHI: r1 r14
      0x012e: PHI (r1v11 java.lang.String) = (r1v6 java.lang.String), (r1v17 java.lang.String) binds: [B:57:0x012a, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r14v20 java.lang.String) = (r14v9 java.lang.String), (r14v23 java.lang.String) binds: [B:57:0x012a, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f4, code lost:
    
        if (r14.emit(r3, r13) == r0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0118, code lost:
    
        if (r14.emit(r3, r13) == r0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0180, code lost:
    
        if (r14.emit(r4, r13) == r0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a4, code lost:
    
        if (r14.emit(r3, r13) == r0) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D8.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
