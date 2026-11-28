package p962y;

import androidx.car.app.model.CarIconSpan;
import androidx.car.app.model.CarSpan;
import androidx.car.app.model.CarText;
import androidx.car.app.model.ClickableSpan;
import androidx.car.app.model.DistanceSpan;
import androidx.car.app.model.DurationSpan;
import androidx.car.app.model.ForegroundCarColorSpan;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: y.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25221c {

    /* JADX INFO: renamed from: b */
    public static final C25221c f86040b;

    /* JADX INFO: renamed from: a */
    public final HashSet<Class<? extends CarSpan>> f86041a;

    static {
        new C25221c(Collections.EMPTY_LIST);
        new C25221c(Arrays.asList(CarIconSpan.class, ClickableSpan.class, DistanceSpan.class, DurationSpan.class, ForegroundCarColorSpan.class));
        new C25221c(Arrays.asList(ClickableSpan.class, DistanceSpan.class, DurationSpan.class));
        new C25221c(Arrays.asList(ForegroundCarColorSpan.class));
        f86040b = new C25221c(Arrays.asList(DistanceSpan.class, DurationSpan.class));
        new C25221c(Arrays.asList(DistanceSpan.class, DurationSpan.class, CarIconSpan.class));
        new C25221c(Arrays.asList(DistanceSpan.class, DurationSpan.class, ForegroundCarColorSpan.class));
        new C25221c(Arrays.asList(DistanceSpan.class, DurationSpan.class, ForegroundCarColorSpan.class, CarIconSpan.class));
    }

    public C25221c(List<Class<? extends CarSpan>> list) {
        this.f86041a = new HashSet<>(list);
    }

    /* JADX INFO: renamed from: a */
    public final void m31328a(List<CarText.SpanWrapper> list) {
        Iterator<CarText.SpanWrapper> it = list.iterator();
        while (it.hasNext()) {
            Class<?> cls = it.next().getCarSpan().getClass();
            if (!this.f86041a.contains(cls)) {
                throw new IllegalArgumentException("CarSpan type is not allowed: ".concat(cls.getSimpleName()));
            }
        }
    }
}
