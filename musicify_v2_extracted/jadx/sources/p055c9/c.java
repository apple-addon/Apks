package p055c9;

import Gj.A;
import Gj.B;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36634a;

        static {
            int[] iArr = new int[ICloudMemberType.values().length];
            try {
                iArr[ICloudMemberType.TEEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ICloudMemberType.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f36634a = iArr;
        }
    }

    public static final String a(ICloudFamilyMember iCloudFamilyMember, boolean z10) {
        l.g(iCloudFamilyMember, "<this>");
        if (z10) {
            String lastName = iCloudFamilyMember.getLastName();
            if (lastName == null) {
                lastName = "";
            }
            String firstName = iCloudFamilyMember.getFirstName();
            return lastName.concat(firstName != null ? firstName : "");
        }
        String firstName2 = iCloudFamilyMember.getFirstName();
        if (firstName2 == null) {
            firstName2 = "";
        }
        String lastName2 = iCloudFamilyMember.getLastName();
        return A.k0(firstName2 + " " + (lastName2 != null ? lastName2 : "")).toString();
    }

    public static final String b(String str) {
        l.g(str, "<this>");
        List listB0 = A.b0(str, new char[]{' ', '.', '@'});
        ArrayList arrayList = new ArrayList();
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            Character chO0 = B.o0((String) it.next());
            String string = chO0 != null ? Character.valueOf(Character.toUpperCase(chO0.charValue())).toString() : null;
            if (string != null) {
                arrayList.add(string);
            }
        }
        return v.j0(v.G0(arrayList, 2), "", null, null, null, 62);
    }
}
