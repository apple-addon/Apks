package p095E7;

import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import java.util.Objects;
import p029B7.InterfaceC0262g;
import p073D7.InterfaceC0809o;

/* JADX INFO: renamed from: E7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1010g {

    /* JADX INFO: renamed from: a */
    public static final C1010g f3225a = new C1010g();

    /* JADX INFO: renamed from: a */
    public static boolean m1733a(int i10, int i11, int i12) {
        return (i11 > 0 && i12 > 0 && i11 < i12 && i10 == 1) || (i11 > 0 && i12 > 0 && i11 >= i12);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC0809o m1734b(MediaEntity mediaEntity) {
        if (!(mediaEntity instanceof Song) && !(mediaEntity instanceof MusicVideo)) {
            return InterfaceC0809o.c.f2732b;
        }
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        if (libraryAttributes == null || !libraryAttributes.getInMyLibrary()) {
            return InterfaceC0809o.c.f2732b;
        }
        C12357a.f44236a.getClass();
        int iM16313i = C12357a.m16313i(mediaEntity);
        if (iM16313i != 0 && iM16313i != 1) {
            if (iM16313i == 2) {
                InterfaceC0809o.f2723a.getClass();
                return InterfaceC0809o.b.f2728d;
            }
            if (iM16313i == 3) {
                InterfaceC0809o.f2723a.getClass();
                return InterfaceC0809o.b.f2730f;
            }
            if (iM16313i != 4) {
                switch (iM16313i) {
                    case 8:
                        InterfaceC0809o.f2723a.getClass();
                        return InterfaceC0809o.b.f2727c;
                    case 9:
                        InterfaceC0809o.f2723a.getClass();
                        return InterfaceC0809o.b.f2729e;
                    case 10:
                        InterfaceC0809o.f2723a.getClass();
                        return InterfaceC0809o.b.f2731g;
                    default:
                        throw new IllegalStateException(("Unhandled @State value " + iM16313i + " in Int.toTrackLibraryState()").toString());
                }
            }
        }
        InterfaceC0809o.f2723a.getClass();
        return InterfaceC0809o.b.f2726b;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX INFO: renamed from: c */
    public static InterfaceC0262g m1735c(MediaEntity mediaEntity, int i10) {
        InterfaceC0262g interfaceC0262g;
        if (mediaEntity == null) {
            return InterfaceC0262g.e.f935a;
        }
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        boolean z10 = false;
        if (libraryAttributes != null && libraryAttributes.getInMyLibrary()) {
            z10 = true;
        }
        LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
        if (libraryAttributes2 == null || libraryAttributes2.getActionButtonState() != 2) {
            LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes3 == null || libraryAttributes3.getActionButtonState() != 4) {
                LibraryAttributes libraryAttributes4 = mediaEntity.getLibraryAttributes();
                if (libraryAttributes4 == null || !libraryAttributes4.getIsDownloaded()) {
                    C12357a.f44236a.getClass();
                    if (C12357a.m16314j(mediaEntity, i10)) {
                        interfaceC0262g = InterfaceC0262g.a.f931a;
                    } else {
                        interfaceC0262g = z10 ? InterfaceC0262g.d.f934a : InterfaceC0262g.e.f935a;
                    }
                } else {
                    interfaceC0262g = InterfaceC0262g.a.f931a;
                }
            } else {
                interfaceC0262g = InterfaceC0262g.c.f933a;
            }
        } else {
            interfaceC0262g = InterfaceC0262g.b.f932a;
        }
        mediaEntity.getId();
        mediaEntity.getTitle();
        Objects.toString(interfaceC0262g);
        return interfaceC0262g;
    }
}
