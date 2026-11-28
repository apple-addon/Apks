package p730k7;

import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.player2.C13908A0;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1723n;
import p282N8.C3931c;

/* JADX INFO: renamed from: k7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19688f {

    /* JADX INFO: renamed from: a */
    public static final String f63488a;

    /* JADX INFO: renamed from: b */
    public static final ClickEvent.ClickTargetType f63489b;

    /* JADX INFO: renamed from: c */
    public static final ClickEvent.ClickActionType f63490c;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String string = AppleMusicApplication.C10541a.m15193a().getString(R.string.tooltip_classical_title);
        C19981l.m26522d(string);
        f63488a = C10083v.m14454j0(new C1723n("\\s+").m2941h(0, string), "", null, null, new C13908A0(6), 30);
        f63489b = ClickEvent.ClickTargetType.button;
        f63490c = ClickEvent.ClickActionType.NAVIGATE;
    }

    /* JADX INFO: renamed from: a */
    public static C3931c m26273a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String targetName = f63489b.getTargetName();
        C3931c c3931c = new C3931c();
        new ArrayList();
        c3931c.f13379a = "OpenInAppleClassical";
        c3931c.f13380b = 0;
        c3931c.f13381c = targetName;
        c3931c.f13382d = null;
        c3931c.f13383e = 0;
        c3931c.f13384f = arrayList;
        c3931c.f13385g = null;
        c3931c.f13387i = null;
        c3931c.f13388j = null;
        c3931c.f13392n = null;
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
        return c3931c;
    }
}
