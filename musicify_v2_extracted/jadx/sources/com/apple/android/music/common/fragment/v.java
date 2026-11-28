package com.apple.android.music.common.fragment;

import Nj.G;
import android.view.View;
import com.apple.android.music.navigation.deeplink.C3833b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$receiveDeepLinks$1", f = "MusicContentFragment.kt", l = {608, 618}, m = "invokeSuspend")
public final class v extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pj.j f41601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3833b f41602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f41604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment f41605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f41606f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(MusicContentFragment musicContentFragment, View view, Continuation<? super v> continuation) {
        super(2, continuation);
        this.f41605e = musicContentFragment;
        this.f41606f = view;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        v vVar = new v(this.f41605e, this.f41606f, continuation);
        vVar.f41604d = obj;
        return vVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082 A[Catch: Exception -> 0x0089, CancellationException -> 0x0198, TryCatch #0 {Exception -> 0x0089, blocks: (B:43:0x00e2, B:45:0x00e6, B:48:0x00f7, B:60:0x016a, B:62:0x0172, B:22:0x007b, B:24:0x0082, B:29:0x008f, B:31:0x009d, B:33:0x00a8, B:35:0x00b6, B:37:0x00c5, B:40:0x00dd, B:63:0x0177, B:49:0x0110, B:51:0x0114, B:53:0x011a, B:54:0x0121, B:55:0x013f, B:57:0x014d, B:58:0x015f), top: B:70:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f A[Catch: Exception -> 0x0089, CancellationException -> 0x0198, TryCatch #0 {Exception -> 0x0089, blocks: (B:43:0x00e2, B:45:0x00e6, B:48:0x00f7, B:60:0x016a, B:62:0x0172, B:22:0x007b, B:24:0x0082, B:29:0x008f, B:31:0x009d, B:33:0x00a8, B:35:0x00b6, B:37:0x00c5, B:40:0x00dd, B:63:0x0177, B:49:0x0110, B:51:0x0114, B:53:0x011a, B:54:0x0121, B:55:0x013f, B:57:0x014d, B:58:0x015f), top: B:70:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x009d A[Catch: Exception -> 0x0089, CancellationException -> 0x0198, TryCatch #0 {Exception -> 0x0089, blocks: (B:43:0x00e2, B:45:0x00e6, B:48:0x00f7, B:60:0x016a, B:62:0x0172, B:22:0x007b, B:24:0x0082, B:29:0x008f, B:31:0x009d, B:33:0x00a8, B:35:0x00b6, B:37:0x00c5, B:40:0x00dd, B:63:0x0177, B:49:0x0110, B:51:0x0114, B:53:0x011a, B:54:0x0121, B:55:0x013f, B:57:0x014d, B:58:0x015f), top: B:70:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6 A[Catch: Exception -> 0x0089, CancellationException -> 0x0198, TryCatch #0 {Exception -> 0x0089, blocks: (B:43:0x00e2, B:45:0x00e6, B:48:0x00f7, B:60:0x016a, B:62:0x0172, B:22:0x007b, B:24:0x0082, B:29:0x008f, B:31:0x009d, B:33:0x00a8, B:35:0x00b6, B:37:0x00c5, B:40:0x00dd, B:63:0x0177, B:49:0x0110, B:51:0x0114, B:53:0x011a, B:54:0x0121, B:55:0x013f, B:57:0x014d, B:58:0x015f), top: B:70:0x00e2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b4 -> B:36:0x00c2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b6 -> B:36:0x00c2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.fragment.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
