package p972y9;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.Request;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: y9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.retrofit.LoggingInterceptor", m24904f = "MediaApiOkHttp.kt", m24905l = {C13449BR.imageUrl}, m24906m = "externalAnisetteSignature")
public final class C25339e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Request f87000a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f87001b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25338d f87002c;

    /* JADX INFO: renamed from: d */
    public int f87003d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25339e(C25338d c25338d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f87002c = c25338d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f87001b = obj;
        this.f87003d |= Integer.MIN_VALUE;
        return this.f87002c.m31384b(this);
    }
}
