package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b7.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {129, C13449BR.errorMode, C13449BR.forceLyricsButtonEnabled, C13449BR.foregroundDrawable, C13449BR.frequencyTxt, C13449BR.friendsSetting}, m24906m = "provideChildrenForRadio")
public final class C9817W extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9819Y f35768a;

    /* JADX INFO: renamed from: b */
    public List f35769b;

    /* JADX INFO: renamed from: c */
    public ArrayList f35770c;

    /* JADX INFO: renamed from: d */
    public Collection f35771d;

    /* JADX INFO: renamed from: e */
    public Iterator f35772e;

    /* JADX INFO: renamed from: f */
    public ArrayList f35773f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f35774g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9819Y f35775h;

    /* JADX INFO: renamed from: j */
    public int f35776j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9817W(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35775h = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35774g = obj;
        this.f35776j |= Integer.MIN_VALUE;
        return this.f35775h.m14153n(0, this, null);
    }
}
