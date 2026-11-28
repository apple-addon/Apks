package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: b7.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.hideDescription}, m24906m = "createRadioQueueProvider")
public final class C9806K extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f35705a;

    /* JADX INFO: renamed from: b */
    public String[] f35706b;

    /* JADX INFO: renamed from: c */
    public String f35707c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f35708d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9819Y f35709e;

    /* JADX INFO: renamed from: f */
    public int f35710f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9806K(C9819Y c9819y, Continuation<? super C9806K> continuation) {
        super(continuation);
        this.f35709e = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35708d = obj;
        this.f35710f |= Integer.MIN_VALUE;
        return this.f35709e.m14142c(null, null, this);
    }
}
