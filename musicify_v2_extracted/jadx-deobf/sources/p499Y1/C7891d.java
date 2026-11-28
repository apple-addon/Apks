package p499Y1;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: renamed from: Y1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7891d extends C7889b {
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ConstraintSets");
        arrayList.add("Variables");
        arrayList.add("Generate");
        arrayList.add("Transitions");
        arrayList.add("KeyFrames");
        arrayList.add("KeyAttributes");
        arrayList.add("KeyPositions");
        arrayList.add("KeyCycles");
    }

    @Override // p499Y1.C7889b, p499Y1.C7890c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7891d) || Objects.equals(m10360f(), ((C7891d) obj).m10360f())) {
            return super.equals(obj);
        }
        return false;
    }
}
