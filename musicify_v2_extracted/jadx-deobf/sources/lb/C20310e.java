package lb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.ErrorCode;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: lb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.api.StoreApi", m24904f = "StoreApi.kt", m24905l = {C13449BR.invitee_first_name, C13449BR.isAvailable}, m24906m = "signIn")
public final class C20310e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C20307b f65964a;

    /* JADX INFO: renamed from: b */
    public ErrorCode f65965b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f65966c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20307b f65967d;

    /* JADX INFO: renamed from: e */
    public int f65968e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20310e(C20307b c20307b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f65967d = c20307b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f65966c = obj;
        this.f65968e |= Integer.MIN_VALUE;
        return this.f65967d.m26798j(false, this);
    }
}
