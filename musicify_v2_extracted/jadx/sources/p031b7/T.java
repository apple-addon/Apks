package p031b7;

import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {BR.spotlightSubtitle}, m = "parseStationsForBroadcasters")
public final class T extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f35203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y f35205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(Y y10, c cVar) {
        super(cVar);
        this.f35205c = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35204b = obj;
        this.f35206d |= Integer.MIN_VALUE;
        return this.f35205c.k(null, this);
    }
}
