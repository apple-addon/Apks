package K3;

import C3.C1005x;
import C3.d0;
import Uf.l0;
import android.media.AudioDescriptor;
import android.os.Build;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: renamed from: K3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1603f {
    public static Uf.E<Integer> a(List<AudioDescriptor> list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            Uf.E.b bVar = Uf.E.f22670b;
            return l0.f22820e;
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(new C1602e()).reversed());
        Iterator<AudioDescriptor> it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorB = A1.i.b(it.next());
            if (audioDescriptorB.getStandard() == 1) {
                byte[] descriptor = audioDescriptorB.getDescriptor();
                if (descriptor.length != 3) {
                    C1005x.g("Invalid SAD length: " + descriptor.length);
                } else {
                    byte b10 = descriptor[0];
                    int i10 = (b10 & 7) + 1;
                    if (((b10 >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(d0.r(i10)));
                    }
                }
            }
        }
        return Uf.E.y(treeSet);
    }
}
