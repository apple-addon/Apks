package Z6;

import android.content.Context;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.actionsheet.C3428t;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.l;
import p338q8.Jd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Context f28202s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, C3428t dataSource, C3568x c3568x) {
        super(context, dataSource, c3568x, null);
        l.g(context, "context");
        l.g(dataSource, "dataSource");
        this.f28202s = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void m(RecyclerView.D d10, int i10, List payloads) {
        d.b bVar = (d.b) d10;
        l.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            l(bVar, i10);
            return;
        }
        Object obj = payloads.get(0);
        HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
        if (map == null || !map.containsKey(Integer.valueOf(i10)) || map.get(Integer.valueOf(i10)) == null) {
            return;
        }
        ViewDataBinding viewDataBinding = bVar.f28219u;
        l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.SmallListHItemBinding");
        Jd jd2 = (Jd) viewDataBinding;
        String str = (String) map.get(Integer.valueOf(i10));
        Integer numValueOf = str != null ? Integer.valueOf((int) (Long.parseLong(str) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE))) : null;
        if (numValueOf != null) {
            jd2.f70295d0.setText(Bj.a.e(this.f28202s, numValueOf.intValue()));
        }
    }
}
