package p216K3;

import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p047C3.C0519d0;
import p195J3.C2498f0;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: K3.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3173V {

    /* JADX INFO: renamed from: a */
    public static final C6809l0 f10422a = AbstractC6765E.m9119E(12);

    /* JADX INFO: renamed from: a */
    public static AbstractC6765E<Integer> m5017a(AudioDeviceInfo audioDeviceInfo) {
        List audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(new C3180e()).reversed());
        Iterator it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileM3984a = C2498f0.m3984a(it.next());
            if (audioProfileM3984a.getEncapsulationType() != 1 && C0519d0.m964I(audioProfileM3984a.getFormat())) {
                for (int i10 : audioProfileM3984a.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i10));
                }
            }
        }
        return AbstractC6765E.m9125y(treeSet);
    }
}
