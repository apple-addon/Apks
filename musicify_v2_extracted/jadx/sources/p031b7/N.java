package p031b7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {BR.needsInputCode, BR.numberSongs, 323}, m = "fetchOriginalShowsEpisodes")
public final class N extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y f35179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f35181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MediaEntity[] f35182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f35183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f35186h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y f35187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35188k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(Y y10, c cVar) {
        super(cVar);
        this.f35187j = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35186h = obj;
        this.f35188k |= Integer.MIN_VALUE;
        return this.f35187j.f(null, this);
    }
}
