package p031b7;

import android.content.Context;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.HomeMediaProvider", f = "HomeMediaProvider.kt", l = {BR.isTrackActionVisible}, m = "createListenNowPersonalizedRadioStation")
public final class C3065c extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3071i f35254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f35256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f35257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f35258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C3071i f35259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35260g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3065c(C3071i c3071i, c cVar) {
        super(cVar);
        this.f35259f = c3071i;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35258e = obj;
        this.f35260g |= Integer.MIN_VALUE;
        return this.f35259f.a(null, this);
    }
}
