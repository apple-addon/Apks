package p220k7;

import Gj.n;
import N8.c;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.player2.A0;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f61884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ClickEvent.ClickTargetType f61885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ClickEvent.ClickActionType f61886c;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String string = AppleMusicApplication.a.a().getString(R.string.tooltip_classical_title);
        l.d(string);
        f61884a = v.j0(new n("\\s+").h(0, string), "", null, null, new A0(6), 30);
        f61885b = ClickEvent.ClickTargetType.button;
        f61886c = ClickEvent.ClickActionType.NAVIGATE;
    }

    public static c a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String targetName = f61885b.getTargetName();
        c cVar = new c();
        new ArrayList();
        cVar.f13212a = "OpenInAppleClassical";
        cVar.f13213b = 0;
        cVar.f13214c = targetName;
        cVar.f13215d = null;
        cVar.f13216e = 0;
        cVar.f13217f = arrayList;
        cVar.f13218g = null;
        cVar.f13220i = null;
        cVar.f13221j = null;
        cVar.f13224n = null;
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
        return cVar;
    }
}
