package K3;

import C3.d0;
import J3.C1337f0;
import Uf.l0;
import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f10304a = Uf.E.E(12);

    public static Uf.E<Integer> a(AudioDeviceInfo audioDeviceInfo) {
        List audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(new C1602e()).reversed());
        Iterator it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileA = C1337f0.a(it.next());
            if (audioProfileA.getEncapsulationType() != 1 && d0.I(audioProfileA.getFormat())) {
                for (int i10 : audioProfileA.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i10));
                }
            }
        }
        return Uf.E.y(treeSet);
    }
}
