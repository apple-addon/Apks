package p487Xa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: Xa.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileCache", m24904f = "SocialProfileCache.kt", m24905l = {336, C13449BR.fullName}, m24906m = "load")
public final class C7770s extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public boolean f26528a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8346a f26529b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f26530c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7768q f26531d;

    /* JADX INFO: renamed from: e */
    public int f26532e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7770s(C7768q c7768q, Continuation<? super C7770s> continuation) {
        super(continuation);
        this.f26531d = c7768q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26530c = obj;
        this.f26532e |= Integer.MIN_VALUE;
        return this.f26531d.m10246b(false, this);
    }
}
