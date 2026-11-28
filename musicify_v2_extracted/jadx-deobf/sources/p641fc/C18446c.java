package p641fc;

import android.content.Context;
import com.apple.android.music.R;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18446c {

    /* JADX INFO: renamed from: a */
    public final Context f59628a;

    /* JADX INFO: renamed from: b */
    public final List<String> f59629b;

    /* JADX INFO: renamed from: c */
    public final float f59630c;

    /* JADX INFO: renamed from: d */
    public final float f59631d;

    /* JADX INFO: renamed from: e */
    public final float f59632e;

    public C18446c(Context context, List<String> incomingColors) {
        C19981l.m26525g(incomingColors, "incomingColors");
        this.f59628a = context;
        this.f59629b = incomingColors;
        float dimension = context.getResources().getDimension(R.dimen.artwork_container_size);
        this.f59630c = dimension;
        float dimension2 = context.getResources().getDimension(R.dimen.expression_5_original_square_size);
        this.f59631d = dimension2;
        this.f59632e = (dimension2 - dimension) / 2;
    }
}
