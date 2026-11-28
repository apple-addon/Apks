package com.apple.android.music.player;

import com.apple.android.music.figarometrics.events.ClickEvent;
import java.util.ArrayList;
import p338q8.X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d1 extends N8.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X2 f46357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f46358e;

    public d1(e1 e1Var, X2 x10) {
        this.f46358e = e1Var;
        this.f46357d = x10;
    }

    @Override // N8.d
    public final ArrayList c() {
        return f();
    }

    @Override // N8.d
    public final ArrayList f() {
        ArrayList arrayListF = super.f();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String targetName = ClickEvent.ClickTargetType.button.getTargetName();
        String string = this.f46358e.K().getString(this.f46357d.f71491c0);
        N8.c cVar = new N8.c();
        new ArrayList();
        cVar.f13212a = "AudioQualityDisclosure";
        cVar.f13213b = 0;
        cVar.f13214c = targetName;
        cVar.f13215d = null;
        cVar.f13216e = 0;
        cVar.f13217f = arrayList;
        cVar.f13218g = null;
        cVar.f13220i = null;
        cVar.f13221j = null;
        cVar.f13224n = string;
        cVar.f13225o = null;
        cVar.f13222k = arrayList2;
        cVar.f13226p = null;
        cVar.f13227q = null;
        cVar.f13228r = false;
        cVar.f13229s = false;
        cVar.l = null;
        cVar.f13223m = null;
        cVar.f13219h = null;
        cVar.f13230t = null;
        arrayListF.add(0, cVar);
        return arrayListF;
    }
}
