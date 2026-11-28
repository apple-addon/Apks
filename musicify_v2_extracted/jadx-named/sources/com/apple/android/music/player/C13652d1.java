package com.apple.android.music.player;

import com.apple.android.music.figarometrics.events.ClickEvent;
import java.util.ArrayList;
import p282N8.C3931c;
import p282N8.C3932d;
import p829q8.AbstractC22262X2;

/* JADX INFO: renamed from: com.apple.android.music.player.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13652d1 extends C3932d {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC22262X2 f47628d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C13655e1 f47629e;

    public C13652d1(C13655e1 c13655e1, AbstractC22262X2 abstractC22262X2) {
        this.f47629e = c13655e1;
        this.f47628d = abstractC22262X2;
    }

    @Override // p282N8.C3932d
    /* JADX INFO: renamed from: c */
    public final ArrayList mo6030c() {
        return mo6033f();
    }

    @Override // p282N8.C3932d
    /* JADX INFO: renamed from: f */
    public final ArrayList mo6033f() {
        ArrayList arrayListMo6033f = super.mo6033f();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String targetName = ClickEvent.ClickTargetType.button.getTargetName();
        String string = this.f47629e.m16067K().getString(this.f47628d.f73199c0);
        C3931c c3931c = new C3931c();
        new ArrayList();
        c3931c.f13379a = "AudioQualityDisclosure";
        c3931c.f13380b = 0;
        c3931c.f13381c = targetName;
        c3931c.f13382d = null;
        c3931c.f13383e = 0;
        c3931c.f13384f = arrayList;
        c3931c.f13385g = null;
        c3931c.f13387i = null;
        c3931c.f13388j = null;
        c3931c.f13392n = string;
        c3931c.f13393o = null;
        c3931c.f13389k = arrayList2;
        c3931c.f13394p = null;
        c3931c.f13395q = null;
        c3931c.f13396r = false;
        c3931c.f13397s = false;
        c3931c.f13390l = null;
        c3931c.f13391m = null;
        c3931c.f13386h = null;
        c3931c.f13398t = null;
        arrayListMo6033f.add(0, c3931c);
        return arrayListMo6033f;
    }
}
