package com.apple.android.music.playback.queue;

import com.apple.android.mediaservices.javanative.common.CFTypes;
import java.util.ArrayList;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface CFUtils {

    /* JADX INFO: compiled from: MusicApp */
    public static class AutoreleasePool<T extends Pointer> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        ArrayList<T> toDeallocate = new ArrayList<>();

        /* JADX WARN: Multi-variable type inference failed */
        public <RealT extends Pointer> RealT autoRelease(T t9) {
            if (t9 != 0) {
                this.toDeallocate.add(t9);
            }
            return t9;
        }

        public void releaseAll() {
            for (T t9 : this.toDeallocate) {
                if (!t9.isNull()) {
                    t9.deallocate();
                }
            }
            this.toDeallocate.clear();
        }
    }

    static Boolean getBoolean(CFTypes.CFDictionary cFDictionary, String str, Boolean bool) {
        if (!cFDictionary.containsKey(str)) {
            return bool;
        }
        CFTypes.CFBoolean cFBoolean = new CFTypes.CFBoolean(cFDictionary.get(str));
        Boolean boolValueOf = Boolean.valueOf(cFBoolean.booleanValue());
        cFBoolean.deallocate();
        return boolValueOf;
    }

    static int getInteger(CFTypes.CFDictionary cFDictionary, String str, int i10) {
        if (!cFDictionary.containsKey(str)) {
            return i10;
        }
        CFTypes.CFNumber cFNumber = new CFTypes.CFNumber(cFDictionary.get(str));
        int iIntValue = cFNumber.intValue();
        cFNumber.deallocate();
        return iIntValue;
    }

    static String getString(CFTypes.CFDictionary cFDictionary, String str, String str2) {
        if (!cFDictionary.containsKey(str)) {
            return str2;
        }
        CFTypes.CFString cFString = new CFTypes.CFString(cFDictionary.get(str));
        String string = cFString.toString();
        cFString.deallocate();
        return string;
    }
}
