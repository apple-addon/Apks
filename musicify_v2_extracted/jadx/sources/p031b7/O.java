package p031b7;

import com.apple.android.music.model.FcKind;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW}, m = "fetchPageData")
public final class O extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y f35189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Y f35190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y f35192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35193e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Y y10, c cVar) {
        super(cVar);
        this.f35192d = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35191c = obj;
        this.f35193e |= Integer.MIN_VALUE;
        return this.f35192d.g(this);
    }
}
