package bb;

import android.content.Context;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import p712ja.C19422c;
import p730k7.C19688f;

/* JADX INFO: renamed from: bb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC9909c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36144a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36145b;

    public /* synthetic */ ViewOnClickListenerC9909c(Object obj, int i10) {
        this.f36144a = i10;
        this.f36145b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f36145b;
        switch (this.f36144a) {
            case 0:
                ExtensionsKt.m19317w((C15221a) obj);
                return;
            case 1:
                int i10 = GenericProfileFragment.f48895y;
                Context context = view.getContext();
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj;
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                String str = C19688f.f63488a;
                map.put("id", str);
                map.put("locationType", ClickEvent.ClickTargetType.bubbleTip);
                map.put("name", str);
                arrayList.add(map);
                EnumC13331b.m16925x(context, arrayList);
                View view2 = genericProfileFragment.f48899d;
                if (view2 == null) {
                    C19981l.m26531m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                view2.setVisibility(8);
                C19422c.m25783i();
                genericProfileFragment.impressionLogger.m6037j(str);
                genericProfileFragment.impressionLogger.m6039l(str);
                return;
            default:
                AlbumPageController.setupPlaybackButtonListeners$lambda$52$lambda$51((AlbumPageController) obj, view);
                return;
        }
    }
}
