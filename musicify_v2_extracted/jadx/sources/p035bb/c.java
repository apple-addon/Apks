package p035bb;

import android.content.Context;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.b;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.social.lightidentity.a;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import p202ja.C5107c;
import p220k7.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35598b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f35597a = i10;
        this.f35598b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f35598b;
        switch (this.f35597a) {
            case 0:
                ExtensionsKt.w((a) obj);
                return;
            case 1:
                int i10 = GenericProfileFragment.f47608y;
                Context context = view.getContext();
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj;
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                String str = f.f61884a;
                map.put("id", str);
                map.put("locationType", ClickEvent.ClickTargetType.bubbleTip);
                map.put("name", str);
                arrayList.add(map);
                b.x(context, arrayList);
                View view2 = genericProfileFragment.f47612d;
                if (view2 == null) {
                    l.m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                view2.setVisibility(8);
                C5107c.i();
                genericProfileFragment.impressionLogger.j(str);
                genericProfileFragment.impressionLogger.l(str);
                return;
            default:
                AlbumPageController.setupPlaybackButtonListeners$lambda$52$lambda$51((AlbumPageController) obj, view);
                return;
        }
    }
}
