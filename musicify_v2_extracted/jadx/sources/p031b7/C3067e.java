package p031b7;

import android.os.Bundle;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.HomeMediaProvider", f = "HomeMediaProvider.kt", l = {BR.impressionIds}, m = "fetchListenNowModule")
public final class C3067e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3071i f35265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f35267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f35268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle f35269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f35270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3071i f35271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35272h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3067e(C3071i c3071i, c cVar) {
        super(cVar);
        this.f35271g = c3071i;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35270f = obj;
        this.f35272h |= Integer.MIN_VALUE;
        return this.f35271g.c(this, null, null);
    }
}
