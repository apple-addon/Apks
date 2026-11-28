package p203jb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.model.responses.AuthenticateStatus;
import p150gi.c;
import p150gi.e;
import p457wb.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.AuthenticationCoordinator", f = "AuthenticationCoordinator.kt", l = {BR.imageUrls, 219, BR.isMadeForYou, BR.isSelected}, m = "authUsingExistingAccount")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f61016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f61017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ErrorCode f61018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f61019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f61020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AuthenticateStatus f61021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f61023h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f61024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f61025k;
    public final /* synthetic */ a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f61026x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, c cVar) {
        super(cVar);
        this.l = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61025k = obj;
        this.f61026x |= Integer.MIN_VALUE;
        return this.l.a(null, this);
    }
}
