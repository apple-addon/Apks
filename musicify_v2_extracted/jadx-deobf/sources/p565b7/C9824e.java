package p565b7;

import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.HomeMediaProvider", m24904f = "HomeMediaProvider.kt", m24905l = {C13449BR.impressionIds}, m24906m = "fetchListenNowModule")
public final class C9824e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9828i f35812a;

    /* JADX INFO: renamed from: b */
    public List f35813b;

    /* JADX INFO: renamed from: c */
    public ArrayList f35814c;

    /* JADX INFO: renamed from: d */
    public Iterator f35815d;

    /* JADX INFO: renamed from: e */
    public Bundle f35816e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f35817f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9828i f35818g;

    /* JADX INFO: renamed from: h */
    public int f35819h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9824e(C9828i c9828i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35818g = c9828i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35817f = obj;
        this.f35819h |= Integer.MIN_VALUE;
        return this.f35818g.m14161c(this, null, null);
    }
}
