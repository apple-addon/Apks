package p216K3;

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
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p002A1.C0028i;
import p003A3.C0055j;
import p047C3.C0519d0;
import p047C3.C0550x;
import p195J3.C2498f0;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.AbstractC6772L;
import p434Uf.AbstractC6837z0;
import p434Uf.C6809l0;
import p512Yf.C7992b;
import p987z3.C25700A;
import p987z3.C25727f;
import p987z3.C25739r;

/* JADX INFO: renamed from: K3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3176a {

    /* JADX INFO: renamed from: e */
    public static final C6809l0 f10431e;

    /* JADX INFO: renamed from: f */
    public static final C3176a f10432f;

    /* JADX INFO: renamed from: g */
    @SuppressLint({"InlinedApi"})
    public static final C6809l0 f10433g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC6767G<Integer, Integer> f10434h;

    /* JADX INFO: renamed from: a */
    public final SparseArray<a> f10435a = new SparseArray<>();

    /* JADX INFO: renamed from: b */
    public final int f10436b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6765E<Integer> f10437c;

    /* JADX INFO: renamed from: d */
    public final AbstractC6765E<Integer> f10438d;

    static {
        C6809l0 c6809l0M9119E = AbstractC6765E.m9119E(12);
        f10431e = c6809l0M9119E;
        f10432f = new C3176a(AbstractC6765E.m9119E(a.f10439d), c6809l0M9119E, C6809l0.f23112e);
        Object[] objArr = {2, 5, 6};
        C13019q.m16759g(3, objArr);
        f10433g = AbstractC6765E.m9123s(3, objArr);
        AbstractC6767G.a aVar = new AbstractC6767G.a(4);
        aVar.mo9098d(5, 6);
        aVar.mo9098d(17, 6);
        aVar.mo9098d(7, 6);
        aVar.mo9098d(30, 10);
        aVar.mo9098d(18, 6);
        aVar.mo9098d(6, 8);
        aVar.mo9098d(8, 8);
        aVar.mo9098d(14, 8);
        f10434h = aVar.m9136a(true);
    }

    public C3176a(C6809l0 c6809l0, AbstractC6765E abstractC6765E, AbstractC6765E abstractC6765E2) {
        for (int i10 = 0; i10 < c6809l0.f23114d; i10++) {
            a aVar = (a) c6809l0.get(i10);
            this.f10435a.put(aVar.f10440a, aVar);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f10435a.size(); i11++) {
            iMax = Math.max(iMax, this.f10435a.valueAt(i11).f10441b);
        }
        this.f10436b = iMax;
        this.f10437c = AbstractC6765E.m9125y(abstractC6765E);
        this.f10438d = AbstractC6765E.m9125y(abstractC6765E2);
    }

    /* JADX INFO: renamed from: a */
    public static C6809l0 m5019a(int i10, int[] iArr) {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            aVar.m9111c(new a(i11, i10));
        }
        return aVar.m9128g();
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
    /* JADX INFO: renamed from: b */
    public static C3176a m5020b(Context context, Intent intent, C25727f c25727f, AudioDeviceInfo audioDeviceInfo, C6809l0 c6809l0) {
        AudioDeviceInfo audioDeviceInfo2;
        int i10;
        int i11;
        AbstractC6765E<Integer> abstractC6765EM9119E;
        AudioDeviceInfo[] devices;
        int type;
        AbstractC6765E<Integer> abstractC6765EM5017a;
        int i12;
        int i13;
        int i14;
        int i15 = 4;
        AudioManager audioManagerM141a = C0055j.m141a(context);
        int i16 = 0;
        if (audioDeviceInfo != null) {
            audioDeviceInfo2 = audioDeviceInfo;
        } else if (Build.VERSION.SDK_INT >= 33) {
            List audioDevicesForAttributes = audioManagerM141a.getAudioDevicesForAttributes(c25727f.m32130c());
            if (audioDevicesForAttributes.isEmpty()) {
                audioDeviceInfo2 = null;
            } else {
                audioDeviceInfo2 = (AudioDeviceInfo) audioDevicesForAttributes.get(0);
            }
        } else {
            audioDeviceInfo2 = null;
        }
        if (audioDeviceInfo2 != null) {
            C6809l0 c6809l1 = C3173V.f10422a;
            boolean zM4980a = C3167O.m4980a(audioDeviceInfo2.getType());
            abstractC6765EM9119E = C3173V.f10422a;
            if (zM4980a) {
                i10 = 4;
                i11 = 0;
            } else {
                if (audioDeviceInfo2.getType() == 1) {
                    abstractC6765EM9119E = AbstractC6765E.m9119E(4);
                } else if (audioDeviceInfo2.getType() == 2) {
                    C0550x.m1062g("Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                } else {
                    int i17 = Build.VERSION.SDK_INT;
                    if (i17 >= 31 && audioDeviceInfo2.getType() == 10) {
                        AbstractC6765E<Integer> abstractC6765EM5017a2 = C3173V.m5017a(audioDeviceInfo2);
                        if (abstractC6765EM5017a2.isEmpty()) {
                            abstractC6765EM5017a2 = C3181f.m5025a(audioDeviceInfo2.getAudioDescriptors());
                            if (!abstractC6765EM5017a2.isEmpty()) {
                            }
                        }
                        i10 = 4;
                        i11 = 0;
                        abstractC6765EM9119E = abstractC6765EM5017a2;
                    } else if (i17 >= 31) {
                        int type2 = audioDeviceInfo2.getType();
                        if (i17 < 31 || type2 != 29) {
                            i10 = 4;
                            i11 = 0;
                            if (i17 >= 31 && ((type = audioDeviceInfo2.getType()) == 11 || type == 12 || (i17 >= 31 && type == 22))) {
                                abstractC6765EM5017a = C3173V.m5017a(audioDeviceInfo2);
                                if (!abstractC6765EM5017a.isEmpty()) {
                                    abstractC6765EM9119E = abstractC6765EM5017a;
                                }
                            }
                        } else {
                            AbstractC6765E<Integer> abstractC6765EM5017a3 = C3173V.m5017a(audioDeviceInfo2);
                            if (abstractC6765EM5017a3.isEmpty()) {
                                List audioDescriptors = audioDeviceInfo2.getAudioDescriptors();
                                if (i17 >= 34) {
                                    if (i17 < 34 || audioDescriptors == null) {
                                        i10 = 4;
                                        i11 = 0;
                                        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                                        abstractC6765EM5017a = C6809l0.f23112e;
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        Iterator it = audioDescriptors.iterator();
                                        while (it.hasNext()) {
                                            AudioDescriptor audioDescriptorM93b = C0028i.m93b(it.next());
                                            if (audioDescriptorM93b.getStandard() == 2) {
                                                byte[] descriptor = audioDescriptorM93b.getDescriptor();
                                                i13 = i16;
                                                i12 = i15;
                                                if (descriptor.length != 3) {
                                                    C0550x.m1062g("Invalid SADB length: " + descriptor.length);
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
                                                            i18 |= C16311C.ROLE_FLAG_EASY_TO_READ;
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
                                        arrayList.sort(new C3179d());
                                        abstractC6765EM5017a = AbstractC6765E.m9125y(arrayList);
                                    }
                                    if (!abstractC6765EM5017a.isEmpty()) {
                                        abstractC6765EM9119E = abstractC6765EM5017a;
                                    }
                                } else {
                                    i10 = 4;
                                    i11 = 0;
                                }
                                abstractC6765EM5017a = C3181f.m5025a(audioDescriptors);
                                if (!abstractC6765EM5017a.isEmpty()) {
                                    abstractC6765EM9119E = abstractC6765EM5017a;
                                }
                            } else {
                                i10 = 4;
                                i11 = 0;
                                abstractC6765EM9119E = abstractC6765EM5017a3;
                            }
                        }
                    } else {
                        i10 = 4;
                        i11 = 0;
                        if (i17 >= 31) {
                            abstractC6765EM5017a = C3173V.m5017a(audioDeviceInfo2);
                            if (!abstractC6765EM5017a.isEmpty()) {
                                abstractC6765EM9119E = abstractC6765EM5017a;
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
            abstractC6765EM9119E = f10431e;
        }
        int i19 = Build.VERSION.SDK_INT;
        AbstractC6767G<Integer, Integer> abstractC6767G = f10434h;
        if (i19 >= 33 && (C0519d0.m967L(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            List directProfilesForAttributes = audioManagerM141a.getDirectProfilesForAttributes(c25727f.m32130c());
            HashMap map = new HashMap();
            map.put(2, new HashSet(C7992b.m10448h1(12)));
            for (int i20 = i11; i20 < directProfilesForAttributes.size(); i20++) {
                AudioProfile audioProfileM3984a = C2498f0.m3984a(directProfilesForAttributes.get(i20));
                if (audioProfileM3984a.getEncapsulationType() != 1) {
                    int format = audioProfileM3984a.getFormat();
                    if (C0519d0.m964I(format) || abstractC6767G.containsKey(Integer.valueOf(format))) {
                        if (map.containsKey(Integer.valueOf(format))) {
                            Set set = (Set) map.get(Integer.valueOf(format));
                            set.getClass();
                            set.addAll(C7992b.m10448h1(audioProfileM3984a.getChannelMasks()));
                        } else {
                            map.put(Integer.valueOf(format), new HashSet(C7992b.m10448h1(audioProfileM3984a.getChannelMasks())));
                        }
                    }
                }
            }
            AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            for (Map.Entry entry : map.entrySet()) {
                aVar.m9111c(new a(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
            }
            return new C3176a(aVar.m9128g(), abstractC6765EM9119E, c6809l0);
        }
        if (audioDeviceInfo2 == null) {
            devices = audioManagerM141a.getDevices(2);
        } else {
            devices = new AudioDeviceInfo[1];
            devices[i11] = audioDeviceInfo2;
        }
        int length = devices.length;
        for (int i21 = i11; i21 < length; i21++) {
            if (C3167O.m4980a(devices[i21].getType())) {
                return new C3176a(AbstractC6765E.m9119E(a.f10439d), abstractC6765EM9119E, c6809l0);
            }
        }
        AbstractC6772L.a aVar2 = new AbstractC6772L.a(i10);
        aVar2.m9111c(2);
        if (C0519d0.m967L(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            AbstractC6765E.b bVar3 = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar3 = new AbstractC6765E.a();
            AbstractC6837z0<Integer> it2 = abstractC6767G.keySet().iterator();
            while (it2.hasNext()) {
                Integer next = it2.next();
                int iIntValue = next.intValue();
                if (Build.VERSION.SDK_INT >= C0519d0.m1003q(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS).build(), c25727f.m32130c())) {
                    aVar3.m9111c(next);
                }
            }
            aVar3.m9111c(2);
            C6809l0 c6809l0M9128g = aVar3.m9128g();
            c6809l0M9128g.getClass();
            aVar2.m9113e(c6809l0M9128g);
            return new C3176a(m5019a(10, C7992b.m10454n1(aVar2.m9156h())), abstractC6765EM9119E, c6809l0);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", i11) == 1;
        if (!z10) {
            String str = Build.MANUFACTURER;
            if (str.equals("Amazon") || str.equals("Xiaomi")) {
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    C6809l0 c6809l2 = f10433g;
                    c6809l2.getClass();
                    aVar2.m9113e(c6809l2);
                }
            }
        } else if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            C6809l0 c6809l3 = f10433g;
            c6809l3.getClass();
            aVar2.m9113e(c6809l3);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C3176a(m5019a(10, C7992b.m10454n1(aVar2.m9156h())), abstractC6765EM9119E, c6809l0);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List<Integer> listM10448h1 = C7992b.m10448h1(intArrayExtra);
            listM10448h1.getClass();
            aVar2.m9113e(listM10448h1);
        }
        return new C3176a(m5019a(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), C7992b.m10454n1(aVar2.m9156h())), abstractC6765EM9119E, c6809l0);
    }

    /* JADX INFO: renamed from: c */
    public final Pair<Integer, Integer> m5021c(C25739r c25739r, C25727f c25727f) {
        String str = c25739r.f88847o;
        str.getClass();
        int iM32058c = C25700A.m32058c(str, c25739r.f88843k);
        if (!f10434h.containsKey(Integer.valueOf(iM32058c))) {
            return null;
        }
        SparseArray<a> sparseArray = this.f10435a;
        if (iM32058c == 18 && !C0519d0.m998l(sparseArray, 18)) {
            iM32058c = 6;
        } else if ((iM32058c == 8 && !C0519d0.m998l(sparseArray, 8)) || (iM32058c == 30 && !C0519d0.m998l(sparseArray, 30))) {
            iM32058c = 7;
        }
        if (!C0519d0.m998l(sparseArray, iM32058c)) {
            return null;
        }
        a aVar = sparseArray.get(iM32058c);
        aVar.getClass();
        int i10 = 0;
        zContains = false;
        boolean zContains = false;
        int i11 = aVar.f10441b;
        AbstractC6772L<Integer> abstractC6772L = aVar.f10442c;
        int i12 = c25739r.f88816G;
        if (i12 == -1 || iM32058c == 18) {
            int i13 = c25739r.f88817H;
            if (i13 == -1) {
                i13 = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS;
            }
            if (abstractC6772L != null) {
                i10 = i11;
            } else {
                for (int i14 = 10; i14 > 0; i14--) {
                    int iM1004r = C0519d0.m1004r(i14);
                    if (iM1004r != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(aVar.f10440a).setSampleRate(i13).setChannelMask(iM1004r).build(), c25727f.m32130c())) {
                        i10 = i14;
                        break;
                    }
                }
            }
            i12 = i10;
        } else if (!c25739r.f88847o.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (abstractC6772L != null) {
                int iM1004r2 = C0519d0.m1004r(i12);
                if (iM1004r2 != 0) {
                    zContains = abstractC6772L.contains(Integer.valueOf(iM1004r2));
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
        int iM1004r3 = C0519d0.m1004r(i12);
        if (iM1004r3 == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM32058c), Integer.valueOf(iM1004r3));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    public final boolean equals(Object obj) {
        boolean zContentEquals;
        if (this != obj) {
            if (obj instanceof C3176a) {
                C3176a c3176a = (C3176a) obj;
                SparseArray<a> sparseArray = this.f10435a;
                SparseArray<a> sparseArray2 = c3176a.f10435a;
                int i10 = C0519d0.f1713a;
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
                if (!zContentEquals || this.f10436b != c3176a.f10436b || !Objects.equals(this.f10437c, c3176a.f10437c) || !Objects.equals(this.f10438d, c3176a.f10438d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iContentHashCode;
        int i10 = this.f10436b * 31;
        SparseArray<a> sparseArray = this.f10435a;
        int i11 = C0519d0.f1713a;
        if (Build.VERSION.SDK_INT >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iHashCode = 17;
            for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i12)) + ((sparseArray.keyAt(i12) + (iHashCode * 31)) * 31);
            }
            iContentHashCode = iHashCode;
        }
        return Objects.hashCode(this.f10438d) + ((Objects.hashCode(this.f10437c) + ((i10 + iContentHashCode) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f10436b + ", audioProfiles=" + this.f10435a + ", speakerLayoutChannelMasks=" + this.f10437c + ", spatializerChannelMasks=" + this.f10438d + "]";
    }

    /* JADX INFO: renamed from: K3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: d */
        public static final a f10439d;

        /* JADX INFO: renamed from: a */
        public final int f10440a;

        /* JADX INFO: renamed from: b */
        public final int f10441b;

        /* JADX INFO: renamed from: c */
        public final AbstractC6772L<Integer> f10442c;

        static {
            a aVar;
            if (Build.VERSION.SDK_INT >= 33) {
                AbstractC6772L.a aVar2 = new AbstractC6772L.a(4);
                for (int i10 = 1; i10 <= 10; i10++) {
                    aVar2.m9111c(Integer.valueOf(C0519d0.m1004r(i10)));
                }
                aVar = new a(2, aVar2.m9156h());
            } else {
                aVar = new a(2, 10);
            }
            f10439d = aVar;
        }

        public a(int i10, Set<Integer> set) {
            this.f10440a = i10;
            AbstractC6772L<Integer> abstractC6772LM9153y = AbstractC6772L.m9153y(set);
            this.f10442c = abstractC6772LM9153y;
            AbstractC6837z0<Integer> it = abstractC6772LM9153y.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(it.next().intValue()));
            }
            this.f10441b = iMax;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f10440a == aVar.f10440a && this.f10441b == aVar.f10441b && Objects.equals(this.f10442c, aVar.f10442c);
        }

        public final int hashCode() {
            int i10 = ((this.f10440a * 31) + this.f10441b) * 31;
            AbstractC6772L<Integer> abstractC6772L = this.f10442c;
            return i10 + (abstractC6772L == null ? 0 : abstractC6772L.hashCode());
        }

        public final String toString() {
            return "AudioProfile[format=" + this.f10440a + ", maxChannelCount=" + this.f10441b + ", channelMasks=" + this.f10442c + "]";
        }

        public a(int i10, int i11) {
            this.f10440a = i10;
            this.f10441b = i11;
            this.f10442c = null;
        }
    }
}
