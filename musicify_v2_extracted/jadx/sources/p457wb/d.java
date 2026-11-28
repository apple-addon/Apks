package p457wb;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.AnisetteProtocolAction", f = "AnisetteProtocolAction.kt", l = {BR.footnote}, m = "startProvisioning")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C6709b f82243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f82244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f82246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6709b f82247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f82248f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(C6709b c6709b, c cVar) {
        super(cVar);
        this.f82247e = c6709b;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f82246d = obj;
        this.f82248f |= Integer.MIN_VALUE;
        return this.f82247e.c(this);
    }
}
