package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: b7.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {C13449BR.icon}, m24906m = "createLibraryQueueProvider")
public final class C9833n extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f35857a;

    /* JADX INFO: renamed from: b */
    public boolean f35858b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f35859c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9797B f35860d;

    /* JADX INFO: renamed from: e */
    public int f35861e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9833n(C9797B c9797b, Continuation<? super C9833n> continuation) {
        super(continuation);
        this.f35860d = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35859c = obj;
        this.f35861e |= Integer.MIN_VALUE;
        return this.f35860d.m14116e(null, null, false, this);
    }
}
