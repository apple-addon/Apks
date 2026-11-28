package p031b7;

import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {129, BR.errorMode, BR.forceLyricsButtonEnabled, BR.foregroundDrawable, BR.frequencyTxt, BR.friendsSetting}, m = "provideChildrenForRadio")
public final class W extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y f35221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f35223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Collection f35224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f35225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f35226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f35227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Y f35228h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35229j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(Y y10, c cVar) {
        super(cVar);
        this.f35228h = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35227g = obj;
        this.f35229j |= Integer.MIN_VALUE;
        return this.f35228h.n(0, this, null);
    }
}
