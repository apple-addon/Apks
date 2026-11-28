package p973ya;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.utils.C15564i;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p201J9.InterfaceC2854a;
import p487Xa.C7753b;
import p829q8.C21996H7;

/* JADX INFO: renamed from: ya.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25368t extends C25359k {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f87074o = 0;

    /* JADX INFO: renamed from: j */
    public final Context f87075j;

    /* JADX INFO: renamed from: k */
    public final boolean f87076k;

    /* JADX INFO: renamed from: l */
    public final boolean f87077l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC2854a f87078m;

    /* JADX INFO: renamed from: n */
    public final LinkedHashSet f87079n;

    public C25368t(Context context, boolean z10, boolean z11, C7753b c7753b, InterfaceC9131C interfaceC9131C, InterfaceC2854a interfaceC2854a) {
        super(c7753b, interfaceC9131C);
        this.f87075j = context;
        this.f87076k = z10;
        this.f87077l = z11;
        this.f87078m = interfaceC2854a;
        this.f87079n = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: c */
    public final String m31389c(CollectionItemView collectionItemView) {
        if (!C19981l.m26521c(this.f87045g, "MORE_TO_HEAR")) {
            return C21996H7.m28648M(this.f87075j, collectionItemView);
        }
        int i10 = C21996H7.f71804c;
        if (!(collectionItemView instanceof RadioStation)) {
            return null;
        }
        String description = ((RadioStation) collectionItemView).getDescription();
        if (TextUtils.isEmpty(description)) {
            return null;
        }
        C15564i c15564i = C15564i.f52666a;
        return Html.fromHtml(description, 0).toString().toUpperCase();
    }
}
