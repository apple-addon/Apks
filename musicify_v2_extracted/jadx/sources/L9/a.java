package L9;

import N8.q;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.figarometrics.events.Event;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends Event {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: L9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0100a {
        private static final /* synthetic */ EnumC0100a[] $VALUES;
        public static final EnumC0100a Authorization;
        public static final EnumC0100a Error;
        public static final EnumC0100a Verification;

        static {
            EnumC0100a enumC0100a = new EnumC0100a("Authorization", 0);
            Authorization = enumC0100a;
            EnumC0100a enumC0100a2 = new EnumC0100a("Verification", 1);
            Verification = enumC0100a2;
            EnumC0100a enumC0100a3 = new EnumC0100a("Error", 2);
            Error = enumC0100a3;
            $VALUES = new EnumC0100a[]{enumC0100a, enumC0100a2, enumC0100a3};
        }

        public EnumC0100a() {
            throw null;
        }

        public static EnumC0100a valueOf(String str) {
            return (EnumC0100a) Enum.valueOf(EnumC0100a.class, str);
        }

        public static EnumC0100a[] values() {
            return (EnumC0100a[]) $VALUES.clone();
        }
    }

    public a(String str, ArrayList arrayList, int i10, String str2) {
        super(Event.EventType.dialog);
        try {
            this.eventData.put("dialogType", EnumC0100a.valueOf("alert").name());
        } catch (IllegalArgumentException unused) {
        }
        this.eventData.put("dialogId", str);
        if (str2 != null && !str2.isEmpty()) {
            this.eventData.put("details", str2);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((C3368b.d) arrayList.get(i11)).getClass();
            HashMap map = new HashMap();
            String str3 = "";
            map.put("targetId", "");
            if ("".equals(contextA.getString(R.string.store_services_dialog_create_id))) {
                str3 = "navigate";
            } else if ("".equals(contextA.getString(R.string.store_services_dialog_use_existing_id))) {
                str3 = "signIn";
            } else if ("".equals(contextA.getString(R.string.cancel))) {
                str3 = "cancel";
            }
            map.put("actionType", str3);
            arrayList2.add(map);
        }
        this.eventData.put("userActions", arrayList2);
        this.eventData.put("actionType", (String) ((Map) arrayList2.get(i10)).get("actionType"));
        this.eventData.put("targetId", (String) ((Map) arrayList2.get(i10)).get("targetId"));
    }

    public a(q qVar, String str, String str2, String str3, String str4, String[] strArr, String str5, String str6, String str7, HashMap map) {
        super(Event.EventType.dialog, qVar);
        if (str != null) {
            this.eventData.put("dialogId", str);
        }
        if (str2 != null) {
            this.eventData.put("dialogType", str2);
        }
        if (str3 != null) {
            this.eventData.put("title", str3);
        }
        if (str4 != null) {
            this.eventData.put("message", str4);
        }
        this.eventData.put("options", Arrays.asList(strArr));
        if (str5 != null) {
            this.eventData.put("targetId", str5);
        }
        if (str6 != null) {
            this.eventData.put("targetType", str6);
        }
        if (str7 != null) {
            this.eventData.put("actionType", str7);
        }
        if (map != null) {
            this.eventData.put("userActions", Collections.singletonList(map));
        }
    }
}
