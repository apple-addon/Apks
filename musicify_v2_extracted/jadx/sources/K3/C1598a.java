package K3;

import C3.C1005x;
import C3.d0;
import J3.C1337f0;
import Uf.l0;
import Uf.z0;
import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p509z3.C7043f;

/* JADX INFO: renamed from: K3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1598a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0 f10312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1598a f10313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"InlinedApi"})
    public static final l0 f10314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Uf.G<Integer, Integer> f10315h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<C0085a> f10316a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uf.E<Integer> f10318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uf.E<Integer> f10319d;

    static {
        l0 l0VarE = Uf.E.E(12);
        f10312e = l0VarE;
        f10313f = new C1598a(Uf.E.E(C0085a.f10320d), l0VarE, l0.f22820e);
        Object[] objArr = {2, 5, 6};
        com.apple.android.music.library3.librarypin.q.g(3, objArr);
        f10314g = Uf.E.s(3, objArr);
        Uf.G.a aVar = new Uf.G.a(4);
        aVar.d(5, 6);
        aVar.d(17, 6);
        aVar.d(7, 6);
        aVar.d(30, 10);
        aVar.d(18, 6);
        aVar.d(6, 8);
        aVar.d(8, 8);
        aVar.d(14, 8);
        f10315h = aVar.a(true);
    }

    public C1598a(l0 l0Var, Uf.E e10, Uf.E e11) {
        for (int i10 = 0; i10 < l0Var.f22822d; i10++) {
            C0085a c0085a = (C0085a) l0Var.get(i10);
            this.f10316a.put(c0085a.f10321a, c0085a);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f10316a.size(); i11++) {
            iMax = Math.max(iMax, this.f10316a.valueAt(i11).f10322b);
        }
        this.f10317b = iMax;
        this.f10318c = Uf.E.y(e10);
        this.f10319d = Uf.E.y(e11);
    }

    public static l0 a(int i10, int[] iArr) {
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.E.a aVar = new Uf.E.a();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            aVar.c(new C0085a(i11, i10));
        }
        return aVar.g();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:123:0x01bc A[PHI: r2 r16 r17
      0x01bc: PHI (r2v22 Uf.E<java.lang.Integer>) = (r2v21 Uf.E<java.lang.Integer>), (r2v23 Uf.E<java.lang.Integer>), (r2v26 Uf.E<java.lang.Integer>) binds: [B:138:0x01ec, B:126:0x01ca, B:122:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r16v3 int) = (r16v2 int), (r16v5 int), (r16v7 int) binds: [B:138:0x01ec, B:126:0x01ca, B:122:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r17v3 int) = (r17v2 int), (r17v5 int), (r17v7 int) binds: [B:138:0x01ec, B:126:0x01ca, B:122:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:193:0x0342  */
    /* JADX WARN: Code duplicated, block: B:195:0x034b  */
    @SuppressLint({"InlinedApi"})
    public static C1598a b(Context context, Intent intent, C7043f c7043f, AudioDeviceInfo audioDeviceInfo, l0 l0Var) {
        AudioDeviceInfo audioDeviceInfo2;
        int i10;
        int i11;
        Uf.E<Integer> E10;
        AudioDeviceInfo[] devices;
        int type;
        Uf.E<Integer> eA;
        int i12;
        int i13;
        int i14;
        int i15 = 4;
        AudioManager audioManagerA = A3.j.a(context);
        int i16 = 0;
        if (audioDeviceInfo != null) {
            audioDeviceInfo2 = audioDeviceInfo;
        } else if (Build.VERSION.SDK_INT >= 33) {
            List audioDevicesForAttributes = audioManagerA.getAudioDevicesForAttributes(c7043f.c());
            if (audioDevicesForAttributes.isEmpty()) {
                audioDeviceInfo2 = null;
            } else {
                audioDeviceInfo2 = (AudioDeviceInfo) audioDevicesForAttributes.get(0);
            }
        } else {
            audioDeviceInfo2 = null;
        }
        if (audioDeviceInfo2 != null) {
            l0 l0Var2 = V.f10304a;
            boolean zA = O.a(audioDeviceInfo2.getType());
            E10 = V.f10304a;
            if (zA) {
                i10 = 4;
                i11 = 0;
            } else {
                if (audioDeviceInfo2.getType() == 1) {
                    E10 = Uf.E.E(4);
                } else if (audioDeviceInfo2.getType() == 2) {
                    C1005x.g("Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                } else {
                    int i17 = Build.VERSION.SDK_INT;
                    if (i17 >= 31 && audioDeviceInfo2.getType() == 10) {
                        Uf.E<Integer> eA2 = V.a(audioDeviceInfo2);
                        if (eA2.isEmpty()) {
                            eA2 = C1603f.a(audioDeviceInfo2.getAudioDescriptors());
                            if (!eA2.isEmpty()) {
                            }
                        }
                        i10 = 4;
                        i11 = 0;
                        E10 = eA2;
                    } else if (i17 >= 31) {
                        int type2 = audioDeviceInfo2.getType();
                        if (i17 < 31 || type2 != 29) {
                            i10 = 4;
                            i11 = 0;
                            if (i17 >= 31 && ((type = audioDeviceInfo2.getType()) == 11 || type == 12 || (i17 >= 31 && type == 22))) {
                                eA = V.a(audioDeviceInfo2);
                                if (!eA.isEmpty()) {
                                    E10 = eA;
                                }
                            }
                        } else {
                            Uf.E<Integer> eA3 = V.a(audioDeviceInfo2);
                            if (eA3.isEmpty()) {
                                List audioDescriptors = audioDeviceInfo2.getAudioDescriptors();
                                if (i17 >= 34) {
                                    if (i17 < 34 || audioDescriptors == null) {
                                        i10 = 4;
                                        i11 = 0;
                                        Uf.E.b bVar = Uf.E.f22670b;
                                        eA = l0.f22820e;
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        Iterator it = audioDescriptors.iterator();
                                        while (it.hasNext()) {
                                            AudioDescriptor audioDescriptorB = A1.i.b(it.next());
                                            if (audioDescriptorB.getStandard() == 2) {
                                                byte[] descriptor = audioDescriptorB.getDescriptor();
                                                i13 = i16;
                                                i12 = i15;
                                                if (descriptor.length != 3) {
                                                    C1005x.g("Invalid SADB length: " + descriptor.length);
                                                } else {
                                                    if (Build.VERSION.SDK_INT < 34 || descriptor.length != 3) {
                                                        i14 = i13;
                                                    } else {
                                                        byte b10 = descriptor[i13];
                                                        int i18 = (b10 & 1) != 0 ? 12 : i13;
                                                        if ((b10 & 2) != 0) {
                                                            i18 |= 32;
                                                        }
                                                        if ((b10 & 4) != 0) {
                                                            i18 |= 16;
                                                        }
                                                        if ((b10 & 8) != 0) {
                                                            i18 |= 192;
                                                        }
                                                        if ((b10 & 16) != 0) {
                                                            i18 |= 1024;
                                                        }
                                                        if ((b10 & 32) != 0) {
                                                            i18 |= 768;
                                                        }
                                                        if ((b10 & 128) != 0) {
                                                            i18 |= 201326592;
                                                        }
                                                        byte b11 = descriptor[1];
                                                        if ((b11 & 1) != 0) {
                                                            i18 |= 81920;
                                                        }
                                                        if ((b11 & 2) != 0) {
                                                            i18 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                                                        }
                                                        if ((b11 & 4) != 0) {
                                                            i18 |= 32768;
                                                        }
                                                        if ((b11 & 8) != 0) {
                                                            i18 |= 6144;
                                                        }
                                                        if ((b11 & 16) != 0) {
                                                            i18 |= 33554432;
                                                        }
                                                        if ((b11 & 32) != 0) {
                                                            i18 |= 262144;
                                                        }
                                                        if ((b11 & 64) != 0) {
                                                            i18 |= 6144;
                                                        }
                                                        if ((b11 & 128) != 0) {
                                                            i18 |= 3145728;
                                                        }
                                                        byte b12 = descriptor[2];
                                                        if ((b12 & 1) != 0) {
                                                            i18 |= 655360;
                                                        }
                                                        if ((b12 & 2) != 0) {
                                                            i18 |= 8388608;
                                                        }
                                                        i14 = (b12 & 4) != 0 ? 20971520 | i18 : i18;
                                                    }
                                                    arrayList.add(Integer.valueOf(i14));
                                                }
                                            } else {
                                                i12 = i15;
                                                i13 = i16;
                                            }
                                            i16 = i13;
                                            i15 = i12;
                                        }
                                        i10 = i15;
                                        i11 = i16;
                                        arrayList.sort(new C1601d());
                                        eA = Uf.E.y(arrayList);
                                    }
                                    if (!eA.isEmpty()) {
                                        E10 = eA;
                                    }
                                } else {
                                    i10 = 4;
                                    i11 = 0;
                                }
                                eA = C1603f.a(audioDescriptors);
                                if (!eA.isEmpty()) {
                                    E10 = eA;
                                }
                            } else {
                                i10 = 4;
                                i11 = 0;
                                E10 = eA3;
                            }
                        }
                    } else {
                        i10 = 4;
                        i11 = 0;
                        if (i17 >= 31) {
                            eA = V.a(audioDeviceInfo2);
                            if (!eA.isEmpty()) {
                                E10 = eA;
                            }
                        }
                    }
                }
                i10 = 4;
                i11 = 0;
            }
        } else {
            i10 = 4;
            i11 = 0;
            E10 = f10312e;
        }
        int i19 = Build.VERSION.SDK_INT;
        Uf.G<Integer, Integer> g10 = f10315h;
        if (i19 >= 33 && (d0.L(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            List directProfilesForAttributes = audioManagerA.getDirectProfilesForAttributes(c7043f.c());
            HashMap map = new HashMap();
            map.put(2, new HashSet(Yf.b.h1(12)));
            for (int i20 = i11; i20 < directProfilesForAttributes.size(); i20++) {
                AudioProfile audioProfileA = C1337f0.a(directProfilesForAttributes.get(i20));
                if (audioProfileA.getEncapsulationType() != 1) {
                    int format = audioProfileA.getFormat();
                    if (d0.I(format) || g10.containsKey(Integer.valueOf(format))) {
                        if (map.containsKey(Integer.valueOf(format))) {
                            Set set = (Set) map.get(Integer.valueOf(format));
                            set.getClass();
                            set.addAll(Yf.b.h1(audioProfileA.getChannelMasks()));
                        } else {
                            map.put(Integer.valueOf(format), new HashSet(Yf.b.h1(audioProfileA.getChannelMasks())));
                        }
                    }
                }
            }
            Uf.E.b bVar2 = Uf.E.f22670b;
            Uf.E.a aVar = new Uf.E.a();
            for (Map.Entry entry : map.entrySet()) {
                aVar.c(new C0085a(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
            }
            return new C1598a(aVar.g(), E10, l0Var);
        }
        if (audioDeviceInfo2 == null) {
            devices = audioManagerA.getDevices(2);
        } else {
            devices = new AudioDeviceInfo[1];
            devices[i11] = audioDeviceInfo2;
        }
        int length = devices.length;
        for (int i21 = i11; i21 < length; i21++) {
            if (O.a(devices[i21].getType())) {
                return new C1598a(Uf.E.E(C0085a.f10320d), E10, l0Var);
            }
        }
        Uf.L.a aVar2 = new Uf.L.a(i10);
        aVar2.c(2);
        if (d0.L(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            Uf.E.b bVar3 = Uf.E.f22670b;
            Uf.E.a aVar3 = new Uf.E.a();
            z0<Integer> it2 = g10.keySet().iterator();
            while (it2.hasNext()) {
                Integer next = it2.next();
                int iIntValue = next.intValue();
                if (Build.VERSION.SDK_INT >= d0.q(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS).build(), c7043f.c())) {
                    aVar3.c(next);
                }
            }
            aVar3.c(2);
            l0 l0VarG = aVar3.g();
            l0VarG.getClass();
            aVar2.e(l0VarG);
            return new C1598a(a(10, Yf.b.n1(aVar2.h())), E10, l0Var);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", i11) == 1;
        if (!z10) {
            String str = Build.MANUFACTURER;
            if (str.equals("Amazon") || str.equals("Xiaomi")) {
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    l0 l0Var3 = f10314g;
                    l0Var3.getClass();
                    aVar2.e(l0Var3);
                }
            }
        } else if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            l0 l0Var4 = f10314g;
            l0Var4.getClass();
            aVar2.e(l0Var4);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C1598a(a(10, Yf.b.n1(aVar2.h())), E10, l0Var);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List<Integer> listH1 = Yf.b.h1(intArrayExtra);
            listH1.getClass();
            aVar2.e(listH1);
        }
        return new C1598a(a(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), Yf.b.n1(aVar2.h())), E10, l0Var);
    }

    public final Pair<Integer, Integer> c(p509z3.r rVar, C7043f c7043f) {
        String str = rVar.f86915o;
        str.getClass();
        int iC = p509z3.A.c(str, rVar.f86912k);
        if (!f10315h.containsKey(Integer.valueOf(iC))) {
            return null;
        }
        SparseArray<C0085a> sparseArray = this.f10316a;
        if (iC == 18 && !d0.l(sparseArray, 18)) {
            iC = 6;
        } else if ((iC == 8 && !d0.l(sparseArray, 8)) || (iC == 30 && !d0.l(sparseArray, 30))) {
            iC = 7;
        }
        if (!d0.l(sparseArray, iC)) {
            return null;
        }
        C0085a c0085a = sparseArray.get(iC);
        c0085a.getClass();
        int i10 = 0;
        zContains = false;
        boolean zContains = false;
        int i11 = c0085a.f10322b;
        Uf.L<Integer> l = c0085a.f10323c;
        int i12 = rVar.f86885G;
        if (i12 == -1 || iC == 18) {
            int i13 = rVar.f86886H;
            if (i13 == -1) {
                i13 = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS;
            }
            if (l != null) {
                i10 = i11;
            } else {
                for (int i14 = 10; i14 > 0; i14--) {
                    int iR = d0.r(i14);
                    if (iR != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(c0085a.f10321a).setSampleRate(i13).setChannelMask(iR).build(), c7043f.c())) {
                        i10 = i14;
                        break;
                    }
                }
            }
            i12 = i10;
        } else if (!rVar.f86915o.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (l != null) {
                int iR2 = d0.r(i12);
                if (iR2 != 0) {
                    zContains = l.contains(Integer.valueOf(iR2));
                }
            } else if (i12 <= i11) {
                zContains = true;
            }
            if (!zContains) {
                return null;
            }
        } else if (i12 > 10) {
            return null;
        }
        int iR3 = d0.r(i12);
        if (iR3 == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iC), Integer.valueOf(iR3));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    public final boolean equals(Object obj) {
        boolean zContentEquals;
        if (this != obj) {
            if (obj instanceof C1598a) {
                C1598a c1598a = (C1598a) obj;
                SparseArray<C0085a> sparseArray = this.f10316a;
                SparseArray<C0085a> sparseArray2 = c1598a.f10316a;
                int i10 = d0.f1720a;
                if (sparseArray == null) {
                    if (sparseArray2 == null) {
                        zContentEquals = true;
                    } else {
                        zContentEquals = false;
                    }
                } else if (sparseArray2 == null) {
                    zContentEquals = false;
                } else if (Build.VERSION.SDK_INT >= 31) {
                    zContentEquals = sparseArray.contentEquals(sparseArray2);
                } else {
                    int size = sparseArray.size();
                    if (size == sparseArray2.size()) {
                        int i11 = 0;
                        while (true) {
                            if (i11 < size) {
                                if (Objects.equals(sparseArray.valueAt(i11), sparseArray2.get(sparseArray.keyAt(i11)))) {
                                    i11++;
                                }
                            } else {
                                zContentEquals = true;
                            }
                        }
                    }
                    zContentEquals = false;
                }
                if (!zContentEquals || this.f10317b != c1598a.f10317b || !Objects.equals(this.f10318c, c1598a.f10318c) || !Objects.equals(this.f10319d, c1598a.f10319d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iContentHashCode;
        int i10 = this.f10317b * 31;
        SparseArray<C0085a> sparseArray = this.f10316a;
        int i11 = d0.f1720a;
        if (Build.VERSION.SDK_INT >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iHashCode = 17;
            for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i12)) + ((sparseArray.keyAt(i12) + (iHashCode * 31)) * 31);
            }
            iContentHashCode = iHashCode;
        }
        return Objects.hashCode(this.f10319d) + ((Objects.hashCode(this.f10318c) + ((i10 + iContentHashCode) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f10317b + ", audioProfiles=" + this.f10316a + ", speakerLayoutChannelMasks=" + this.f10318c + ", spatializerChannelMasks=" + this.f10319d + "]";
    }

    /* JADX INFO: renamed from: K3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0085a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0085a f10320d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uf.L<Integer> f10323c;

        static {
            C0085a c0085a;
            if (Build.VERSION.SDK_INT >= 33) {
                Uf.L.a aVar = new Uf.L.a(4);
                for (int i10 = 1; i10 <= 10; i10++) {
                    aVar.c(Integer.valueOf(d0.r(i10)));
                }
                c0085a = new C0085a(2, aVar.h());
            } else {
                c0085a = new C0085a(2, 10);
            }
            f10320d = c0085a;
        }

        public C0085a(int i10, Set<Integer> set) {
            this.f10321a = i10;
            Uf.L<Integer> lY = Uf.L.y(set);
            this.f10323c = lY;
            z0<Integer> it = lY.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(it.next().intValue()));
            }
            this.f10322b = iMax;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0085a)) {
                return false;
            }
            C0085a c0085a = (C0085a) obj;
            return this.f10321a == c0085a.f10321a && this.f10322b == c0085a.f10322b && Objects.equals(this.f10323c, c0085a.f10323c);
        }

        public final int hashCode() {
            int i10 = ((this.f10321a * 31) + this.f10322b) * 31;
            Uf.L<Integer> l = this.f10323c;
            return i10 + (l == null ? 0 : l.hashCode());
        }

        public final String toString() {
            return "AudioProfile[format=" + this.f10321a + ", maxChannelCount=" + this.f10322b + ", channelMasks=" + this.f10323c + "]";
        }

        public C0085a(int i10, int i11) {
            this.f10321a = i10;
            this.f10322b = i11;
            this.f10323c = null;
        }
    }
}
