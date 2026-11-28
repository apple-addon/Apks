package p524Z6;

import android.content.Context;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.actionsheet.C11722t;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p041Bj.C0433a;
import p829q8.AbstractC22036Jd;

/* JADX INFO: renamed from: Z6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8235b extends C8237d {

    /* JADX INFO: renamed from: s */
    public final Context f28602s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8235b(Context context, C11722t dataSource, C12175x c12175x) {
        super(context, dataSource, c12175x, null);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(dataSource, "dataSource");
        this.f28602s = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: m */
    public final void mo10765m(RecyclerView.AbstractC9399D abstractC9399D, int i10, List payloads) {
        C8237d.b bVar = (C8237d.b) abstractC9399D;
        C19981l.m26525g(payloads, "payloads");
        if (payloads.isEmpty()) {
            mo196l(bVar, i10);
            return;
        }
        Object obj = payloads.get(0);
        HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
        if (map == null || !map.containsKey(Integer.valueOf(i10)) || map.get(Integer.valueOf(i10)) == null) {
            return;
        }
        ViewDataBinding viewDataBinding = bVar.f28620u;
        C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.SmallListHItemBinding");
        AbstractC22036Jd abstractC22036Jd = (AbstractC22036Jd) viewDataBinding;
        String str = (String) map.get(Integer.valueOf(i10));
        Integer numValueOf = str != null ? Integer.valueOf((int) (Long.parseLong(str) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE))) : null;
        if (numValueOf != null) {
            abstractC22036Jd.f72003d0.setText(C0433a.m809e(this.f28602s, numValueOf.intValue()));
        }
    }
}
