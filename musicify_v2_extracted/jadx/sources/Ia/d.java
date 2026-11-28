package Ia;

import Fa.l;
import Fa.n;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Drawable f7557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Drawable f7558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Drawable f7559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Drawable f7560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Drawable f7561e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static MediaEntity a(AbstractC3245w abstractC3245w) {
            MediaEntity mediaEntity = abstractC3245w instanceof l ? ((l) abstractC3245w).f4190x : null;
            if (abstractC3245w instanceof Fa.g) {
                mediaEntity = ((Fa.g) abstractC3245w).f4171x;
            }
            if (abstractC3245w instanceof n) {
                mediaEntity = ((n) abstractC3245w).f4200x;
            }
            if (abstractC3245w instanceof p337q7.c) {
                mediaEntity = ((p337q7.c) abstractC3245w).f69435k;
            }
            return abstractC3245w instanceof p337q7.e ? ((p337q7.e) abstractC3245w).f69464x : mediaEntity;
        }

        public static void b(RecyclerView recyclerView, Ha.a aVar) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(AbstractC3245w.class);
            new p(new Ia.a(new b.a(recyclerView, arrayList), new c(aVar))).i(recyclerView);
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        f7557a = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_delete);
        f7558b = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_add);
        f7559c = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_download);
        f7560d = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_playnext);
        f7561e = AppleMusicApplication.a.a().getDrawable(R.drawable.ic_swipe_addtoqueue);
    }
}
