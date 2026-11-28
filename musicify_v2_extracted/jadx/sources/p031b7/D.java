package p031b7;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.MediaItemGenerator", f = "MediaItemGenerator.kt", l = {94, 99}, m = "convertMediaEntity")
public final class D extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H f35122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaEntity f35123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f35124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f35125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f35126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f35127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H f35128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35129h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(H h3, c cVar) {
        super(cVar);
        this.f35128g = h3;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35127f = obj;
        this.f35129h |= Integer.MIN_VALUE;
        return this.f35128g.d(null, null, null, this);
    }
}
