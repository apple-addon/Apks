package ya;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import androidx.lifecycle.C;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.utils.C4153i;
import java.util.LinkedHashSet;
import p338q8.H7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f85182o = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f85183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f85184k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J9.a f85185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashSet f85186n;

    public t(Context context, boolean z10, boolean z11, Xa.b bVar, C c10, J9.a aVar) {
        super(bVar, c10);
        this.f85183j = context;
        this.f85184k = z10;
        this.l = z11;
        this.f85185m = aVar;
        this.f85186n = new LinkedHashSet();
    }

    public final String c(CollectionItemView collectionItemView) {
        if (!kotlin.jvm.internal.l.c(this.f85153g, "MORE_TO_HEAR")) {
            return H7.M(this.f85183j, collectionItemView);
        }
        int i10 = H7.f70096c;
        if (!(collectionItemView instanceof RadioStation)) {
            return null;
        }
        String description = ((RadioStation) collectionItemView).getDescription();
        if (TextUtils.isEmpty(description)) {
            return null;
        }
        C4153i c4153i = C4153i.f51285a;
        return Html.fromHtml(description, 0).toString().toUpperCase();
    }
}
