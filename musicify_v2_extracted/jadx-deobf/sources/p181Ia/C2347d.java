package p181Ia;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import p119Fa.C1379g;
import p119Fa.C1384l;
import p119Fa.C1386n;
import p160Ha.InterfaceC1910a;
import p828q7.C21859c;
import p828q7.C21861e;

/* JADX INFO: renamed from: Ia.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2347d {

    /* JADX INFO: renamed from: a */
    public static final Drawable f7637a;

    /* JADX INFO: renamed from: b */
    public static final Drawable f7638b;

    /* JADX INFO: renamed from: c */
    public static final Drawable f7639c;

    /* JADX INFO: renamed from: d */
    public static final Drawable f7640d;

    /* JADX INFO: renamed from: e */
    public static final Drawable f7641e;

    /* JADX INFO: renamed from: Ia.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static MediaEntity m3721a(AbstractC10469w abstractC10469w) {
            MediaEntity mediaEntity = abstractC10469w instanceof C1384l ? ((C1384l) abstractC10469w).f4208x : null;
            if (abstractC10469w instanceof C1379g) {
                mediaEntity = ((C1379g) abstractC10469w).f4188x;
            }
            if (abstractC10469w instanceof C1386n) {
                mediaEntity = ((C1386n) abstractC10469w).f4218x;
            }
            if (abstractC10469w instanceof C21859c) {
                mediaEntity = ((C21859c) abstractC10469w).f71141k;
            }
            return abstractC10469w instanceof C21861e ? ((C21861e) abstractC10469w).f71171x : mediaEntity;
        }

        /* JADX INFO: renamed from: b */
        public static void m3722b(RecyclerView recyclerView, InterfaceC1910a interfaceC1910a) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(AbstractC10469w.class);
            new C9447p(new C2344a(new AbstractC2345b.a(recyclerView, arrayList), new C2346c(interfaceC1910a))).m13752i(recyclerView);
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        f7637a = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_delete);
        f7638b = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_add);
        f7639c = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_download);
        f7640d = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_playnext);
        f7641e = AppleMusicApplication.C10541a.m15193a().getDrawable(R.drawable.ic_swipe_addtoqueue);
    }
}
