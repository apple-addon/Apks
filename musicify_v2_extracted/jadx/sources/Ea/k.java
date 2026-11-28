package Ea;

import Nj.G;
import android.content.Context;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper$search$3", f = "VoiceSearchHelper.kt", l = {BR.showButton, 383, BR.showDescription, BR.showShareButtons, BR.softKeyboardHeight}, m = "invokeSuspend")
public final class k extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a.C0036a f3340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f3344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f3345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a.C0036a f3346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3347h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, String str, a.C0036a c0036a, String str2, Continuation continuation) {
        super(2, continuation);
        this.f3344e = context;
        this.f3345f = str;
        this.f3346g = c0036a;
        this.f3347h = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        k kVar = new k(this.f3344e, this.f3345f, this.f3346g, this.f3347h, continuation);
        kVar.f3343d = obj;
        return kVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb A[PHI: r0
      0x00bb: PHI (r0v7 Nj.G) = (r0v5 Nj.G), (r0v6 Nj.G), (r0v26 Nj.G) binds: [B:24:0x0084, B:36:0x00b7, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x011e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137  */
    /* JADX WARN: Code duplicated, block: B:68:0x016a  */
    /* JADX WARN: Code duplicated, block: B:70:0x016e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0174  */
    /* JADX WARN: Code duplicated, block: B:74:0x017a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0185 A[Catch: g -> 0x01b0, Exception -> 0x01bf, TryCatch #1 {Exception -> 0x01bf, blocks: (B:13:0x003a, B:82:0x0199, B:84:0x01a3, B:87:0x01aa, B:90:0x01b2, B:76:0x0181, B:78:0x0185, B:91:0x01bb), top: B:110:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0196  */
    /* JADX WARN: Code duplicated, block: B:81:0x0197  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a3 A[Catch: g -> 0x01b0, Exception -> 0x01bf, TryCatch #1 {Exception -> 0x01bf, blocks: (B:13:0x003a, B:82:0x0199, B:84:0x01a3, B:87:0x01aa, B:90:0x01b2, B:76:0x0181, B:78:0x0185, B:91:0x01bb), top: B:110:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b2 A[Catch: g -> 0x01b0, Exception -> 0x01bf, TryCatch #1 {Exception -> 0x01bf, blocks: (B:13:0x003a, B:82:0x0199, B:84:0x01a3, B:87:0x01aa, B:90:0x01b2, B:76:0x0181, B:78:0x0185, B:91:0x01bb), top: B:110:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01bb A[Catch: g -> 0x01b0, Exception -> 0x01bf, TRY_LEAVE, TryCatch #1 {Exception -> 0x01bf, blocks: (B:13:0x003a, B:82:0x0199, B:84:0x01a3, B:87:0x01aa, B:90:0x01b2, B:76:0x0181, B:78:0x0185, B:91:0x01bb), top: B:110:0x0015 }] */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ea, code lost:
    
        if (r0 == r2) goto L103;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ea.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
