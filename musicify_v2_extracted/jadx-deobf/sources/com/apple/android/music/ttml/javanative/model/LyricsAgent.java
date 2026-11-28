package com.apple.android.music.ttml.javanative.model;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.StdVector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/model/LyricsAgent.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class LyricsAgent {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"LyricsAgent"})
    public static class LyricsAgentNative extends Pointer {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC15354a {
            private static final /* synthetic */ EnumC15354a[] $VALUES;
            public static final EnumC15354a Alias;
            public static final EnumC15354a Family;
            public static final EnumC15354a Full;
            public static final EnumC15354a Given;
            public static final EnumC15354a None;
            public static final EnumC15354a Other;

            static {
                EnumC15354a enumC15354a = new EnumC15354a("None", 0);
                None = enumC15354a;
                EnumC15354a enumC15354a2 = new EnumC15354a("Full", 1);
                Full = enumC15354a2;
                EnumC15354a enumC15354a3 = new EnumC15354a("Family", 2);
                Family = enumC15354a3;
                EnumC15354a enumC15354a4 = new EnumC15354a("Given", 3);
                Given = enumC15354a4;
                EnumC15354a enumC15354a5 = new EnumC15354a("Alias", 4);
                Alias = enumC15354a5;
                EnumC15354a enumC15354a6 = new EnumC15354a("Other", 5);
                Other = enumC15354a6;
                $VALUES = new EnumC15354a[]{enumC15354a, enumC15354a2, enumC15354a3, enumC15354a4, enumC15354a5, enumC15354a6};
            }

            public EnumC15354a() {
                throw null;
            }

            public static EnumC15354a valueOf(String str) {
                return (EnumC15354a) Enum.valueOf(EnumC15354a.class, str);
            }

            public static EnumC15354a[] values() {
                return (EnumC15354a[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC15355b {
            private static final /* synthetic */ EnumC15355b[] $VALUES;
            public static final EnumC15355b Character;
            public static final EnumC15355b Group;
            public static final EnumC15355b None;
            public static final EnumC15355b Organization;
            public static final EnumC15355b Other;
            public static final EnumC15355b Person;

            static {
                EnumC15355b enumC15355b = new EnumC15355b("None", 0);
                None = enumC15355b;
                EnumC15355b enumC15355b2 = new EnumC15355b("Person", 1);
                Person = enumC15355b2;
                EnumC15355b enumC15355b3 = new EnumC15355b("Character", 2);
                Character = enumC15355b3;
                EnumC15355b enumC15355b4 = new EnumC15355b("Group", 3);
                Group = enumC15355b4;
                EnumC15355b enumC15355b5 = new EnumC15355b("Organization", 4);
                Organization = enumC15355b5;
                EnumC15355b enumC15355b6 = new EnumC15355b("Other", 5);
                Other = enumC15355b6;
                $VALUES = new EnumC15355b[]{enumC15355b, enumC15355b2, enumC15355b3, enumC15355b4, enumC15355b5, enumC15355b6};
            }

            public EnumC15355b() {
                throw null;
            }

            public static EnumC15355b valueOf(String str) {
                return (EnumC15355b) Enum.valueOf(EnumC15355b.class, str);
            }

            public static EnumC15355b[] values() {
                return (EnumC15355b[]) $VALUES.clone();
            }
        }

        public LyricsAgentNative() {
            allocate();
        }

        private native void allocate();

        @ByVal
        @Name({"getNameTypesAsInts"})
        @StdVector
        private native int[] getNameTypes_();

        @Name({"getName"})
        @StdString
        private native String getName_(@Cast({"LyricsAgent::NameType"}) long j10);

        @Name({"getType"})
        private native long getType_();

        @StdString
        public native String getId();

        public String getName(EnumC15354a enumC15354a) {
            return getName_(enumC15354a.ordinal());
        }

        public EnumC15354a[] getNameTypes() {
            int[] nameTypes_ = getNameTypes_();
            EnumC15354a[] enumC15354aArr = new EnumC15354a[nameTypes_.length];
            for (int i10 = 0; i10 < nameTypes_.length; i10++) {
                enumC15354aArr[i10] = EnumC15354a.values()[nameTypes_[i10]];
            }
            return enumC15354aArr;
        }

        public EnumC15355b getType() {
            return EnumC15355b.values()[(int) getType_()];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<LyricsAgent>"})
    @Namespace("")
    public static class LyricsAgentPtr extends Pointer {
        public static LyricsAgentPtr create() {
            return createSharedPtr();
        }

        @ByVal
        @Name({"std::make_shared<LyricsAgent>"})
        @Namespace("")
        private static native LyricsAgentPtr createSharedPtr();

        public native LyricsAgentNative get();
    }
}
