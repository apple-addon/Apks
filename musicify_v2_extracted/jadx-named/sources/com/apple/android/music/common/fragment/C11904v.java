package com.apple.android.music.common.fragment;

import android.view.View;
import com.apple.android.music.navigation.deeplink.C13394b;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p334Pj.InterfaceC4684j;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$receiveDeepLinks$1", m24904f = "MusicContentFragment.kt", m24905l = {608, 618}, m24906m = "invokeSuspend")
public final class C11904v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC4684j f42794a;

    /* JADX INFO: renamed from: b */
    public C13394b f42795b;

    /* JADX INFO: renamed from: c */
    public int f42796c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f42797d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ MusicContentFragment f42798e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ View f42799f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11904v(MusicContentFragment musicContentFragment, View view, Continuation<? super C11904v> continuation) {
        super(2, continuation);
        this.f42798e = musicContentFragment;
        this.f42799f = view;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C11904v c11904v = new C11904v(this.f42798e, this.f42799f, continuation);
        c11904v.f42797d = obj;
        return c11904v;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11904v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.fragment.C11904v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
