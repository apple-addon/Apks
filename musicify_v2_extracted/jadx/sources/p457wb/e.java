package p457wb;

import com.apple.android.music.playback.BR;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.protocolactions.AnisetteProtocolAction", f = "AnisetteProtocolAction.kt", l = {BR.isDarkBG}, m = "syncMachine")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C6709b f82249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f82250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6709b f82251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f82252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(C6709b c6709b, c cVar) {
        super(cVar);
        this.f82251c = c6709b;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f82250b = obj;
        this.f82252d |= Integer.MIN_VALUE;
        return this.f82251c.d(this);
    }
}
