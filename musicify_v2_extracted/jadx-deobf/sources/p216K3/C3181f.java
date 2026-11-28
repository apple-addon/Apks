package p216K3;

import android.media.AudioDescriptor;
import android.os.Build;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p002A1.C0028i;
import p047C3.C0519d0;
import p047C3.C0550x;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: K3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3181f {
    /* JADX INFO: renamed from: a */
    public static AbstractC6765E<Integer> m5025a(List<AudioDescriptor> list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            return C6809l0.f23112e;
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(new C3180e()).reversed());
        Iterator<AudioDescriptor> it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorM93b = C0028i.m93b(it.next());
            if (audioDescriptorM93b.getStandard() == 1) {
                byte[] descriptor = audioDescriptorM93b.getDescriptor();
                if (descriptor.length != 3) {
                    C0550x.m1062g("Invalid SAD length: " + descriptor.length);
                } else {
                    byte b10 = descriptor[0];
                    int i10 = (b10 & 7) + 1;
                    if (((b10 >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(C0519d0.m1004r(i10)));
                    }
                }
            }
        }
        return AbstractC6765E.m9125y(treeSet);
    }
}
