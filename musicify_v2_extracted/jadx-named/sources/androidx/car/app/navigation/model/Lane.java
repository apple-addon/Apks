package androidx.car.app.navigation.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p040Bi.C0414e;
import p138G8.C1592m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Lane {
    private final List<LaneDirection> mDirections;

    public Lane(List<LaneDirection> list) {
        this.mDirections = C0414e.m743l(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Lane) {
            return Objects.equals(this.mDirections, ((Lane) obj).mDirections);
        }
        return false;
    }

    public List<LaneDirection> getDirections() {
        List<LaneDirection> list = this.mDirections;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public int hashCode() {
        return Objects.hashCode(this.mDirections);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[direction count: ");
        List<LaneDirection> list = this.mDirections;
        return C1592m.m2677b(list != null ? list.size() : 0, "]", sb2);
    }

    private Lane() {
        this.mDirections = Collections.EMPTY_LIST;
    }
}
