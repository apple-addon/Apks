package p031b7;

import android.os.Bundle;
import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {BR.subTitle, BR.thumbnailImageUrl, BR.tileTitle}, m = "provideChildrenForBroadcasters")
public final class V extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f35214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f35217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f35218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Y f35219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35220g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(Y y10, c cVar) {
        super(cVar);
        this.f35219f = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35218e = obj;
        this.f35220g |= Integer.MIN_VALUE;
        return this.f35219f.m(this, null, null);
    }
}
