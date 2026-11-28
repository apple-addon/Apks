package p713jb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.model.responses.AuthenticateStatus;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p931wb.C24657h;

/* JADX INFO: renamed from: jb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.AuthenticationCoordinator", m24904f = "AuthenticationCoordinator.kt", m24905l = {C13449BR.imageUrls, 219, C13449BR.isMadeForYou, C13449BR.isSelected}, m24906m = "authUsingExistingAccount")
public final class C19477b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19476a f62604a;

    /* JADX INFO: renamed from: b */
    public C24657h f62605b;

    /* JADX INFO: renamed from: c */
    public ErrorCode f62606c;

    /* JADX INFO: renamed from: d */
    public Object f62607d;

    /* JADX INFO: renamed from: e */
    public Object f62608e;

    /* JADX INFO: renamed from: f */
    public AuthenticateStatus f62609f;

    /* JADX INFO: renamed from: g */
    public int f62610g;

    /* JADX INFO: renamed from: h */
    public int f62611h;

    /* JADX INFO: renamed from: j */
    public int f62612j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f62613k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C19476a f62614l;

    /* JADX INFO: renamed from: x */
    public int f62615x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19477b(C19476a c19476a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62614l = c19476a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62613k = obj;
        this.f62615x |= Integer.MIN_VALUE;
        return this.f62614l.m25832a(null, this);
    }
}
