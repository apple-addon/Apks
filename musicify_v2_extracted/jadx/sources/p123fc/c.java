package p123fc;

import android.content.Context;
import com.apple.android.music.R;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f58083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f58084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f58085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f58086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f58087e;

    public c(Context context, List<String> incomingColors) {
        l.g(incomingColors, "incomingColors");
        this.f58083a = context;
        this.f58084b = incomingColors;
        float dimension = context.getResources().getDimension(R.dimen.artwork_container_size);
        this.f58085c = dimension;
        float dimension2 = context.getResources().getDimension(R.dimen.expression_5_original_square_size);
        this.f58086d = dimension2;
        this.f58087e = (dimension2 - dimension) / 2;
    }
}
