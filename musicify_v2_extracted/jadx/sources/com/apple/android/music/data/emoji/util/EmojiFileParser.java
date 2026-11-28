package com.apple.android.music.data.emoji.util;

import Gj.A;
import Gj.C1150b;
import Gj.w;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.m0;
import android.content.Context;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.data.emoji.remote.exception.EmojiFileFormatInvalid;
import com.apple.android.music.data.emoji.remote.model.EmojiStatus;
import com.apple.android.music.data.emoji.remote.model.EmojiWebData;
import com.apple.android.music.data.emoji.remote.model.EmojiWebResult;
import com.google.android.exoplayer2.C;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u0011H\u0002¢\u0006\u0004\b(\u0010\u001aR\u001c\u0010*\u001a\n )*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u0010.\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010+R\u0014\u0010/\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00100\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010+R\u0016\u00101\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0016\u00104\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010+R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010+R&\u00108\u001a\u0012\u0012\u0004\u0012\u00020$06j\b\u0012\u0004\u0012\u00020$`78\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010+R\u0016\u0010;\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010+R&\u0010<\u001a\u0012\u0012\u0004\u0012\u00020$06j\b\u0012\u0004\u0012\u00020$`78\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0016\u0010\u001b\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010+R\u0016\u0010=\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00102¨\u0006>"}, d2 = {"Lcom/apple/android/music/data/emoji/util/EmojiFileParser;", "", "<init>", "()V", "Ljava/io/BufferedReader;", "bufferedReader", "Ljava/io/InputStreamReader;", "inputStreamReader", "LQj/g;", "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;", "parseFile", "(Ljava/io/BufferedReader;Ljava/io/InputStreamReader;)LQj/g;", "Landroid/content/Context;", "context", "", "extractMinimalInformationFromFile", "(Landroid/content/Context;Ljava/io/BufferedReader;)V", "", EmojiClass.COLUMN_EMOJI_STATUS, "Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;", "getEmojiStatusValue", "(Ljava/lang/String;)Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;", "resetAllVariables", "line", "", "shouldWriteLine", "(Ljava/lang/String;)Z", "valueToSkipTo", "skipUntilIsFound", "(Ljava/lang/String;Ljava/lang/String;)Z", "parseLine", "(Ljava/lang/String;)V", "parseFormatKey", "(Ljava/lang/String;)Ljava/lang/String;", "parseGroupKey", "parseSubGroupKey", "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;", "parseEmojiLine", "(Ljava/lang/String;)Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;", "name", "emojiIsAVariation", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "GROUP_KEY", "SUB_GROUP_KEY", "EOF", "FORMAT_KEY", "FORMAT_VALUE", "isFileFormatValid", "Z", "isEOF", "currentGroupName", "currentSubGroupName", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "currentEmojiDataList", "Ljava/util/ArrayList;", "groupNameToEmit", "subGroupNameToEmit", "emojiListToEmit", "shouldEmit", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiFileParser {
    public static final int $stable;
    private static final String EOF = "#EOF";
    private static final String FORMAT_KEY = "# Format:";
    private static final String FORMAT_VALUE = "code points; status # emoji name";
    private static final String GROUP_KEY = "# group:";
    public static final EmojiFileParser INSTANCE;
    private static final String SUB_GROUP_KEY = "# subgroup:";
    private static final String TAG;
    private static ArrayList<EmojiWebData> currentEmojiDataList;
    private static String currentGroupName;
    private static String currentSubGroupName;
    private static ArrayList<EmojiWebData> emojiListToEmit;
    private static String groupNameToEmit;
    private static boolean isEOF;
    private static boolean isFileFormatValid;
    private static boolean shouldEmit;
    private static String subGroupNameToEmit;
    private static String valueToSkipTo;

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.util.EmojiFileParser$parseFile$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.util.EmojiFileParser$parseFile$1", f = "EmojiFileParser.kt", l = {92, 109, 114}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<InterfaceC1833h<? super EmojiWebResult>, Continuation<? super Unit>, Object> {
        final /* synthetic */ BufferedReader $bufferedReader;
        final /* synthetic */ InputStreamReader $inputStreamReader;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BufferedReader bufferedReader, InputStreamReader inputStreamReader, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bufferedReader = bufferedReader;
            this.$inputStreamReader = inputStreamReader;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$bufferedReader, this.$inputStreamReader, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super EmojiWebResult> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x004c A[Catch: all -> 0x0014, IOException -> 0x00a9, TryCatch #0 {IOException -> 0x00a9, blocks: (B:52:0x00fa, B:53:0x0105, B:26:0x004c, B:29:0x0053, B:42:0x00ad, B:44:0x00b7, B:46:0x00c3, B:47:0x00ca, B:49:0x00da, B:24:0x0044), top: B:73:0x0044 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a4 A[PHI: r12
          0x00a4: PHI (r12v3 java.io.BufferedReader) = (r12v2 java.io.BufferedReader), (r12v5 java.io.BufferedReader) binds: [B:38:0x00a2, B:62:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x00b7 A[Catch: all -> 0x0014, IOException -> 0x00a9, TryCatch #0 {IOException -> 0x00a9, blocks: (B:52:0x00fa, B:53:0x0105, B:26:0x004c, B:29:0x0053, B:42:0x00ad, B:44:0x00b7, B:46:0x00c3, B:47:0x00ca, B:49:0x00da, B:24:0x0044), top: B:73:0x0044 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00da A[Catch: all -> 0x0014, IOException -> 0x00a9, TryCatch #0 {IOException -> 0x00a9, blocks: (B:52:0x00fa, B:53:0x0105, B:26:0x004c, B:29:0x0053, B:42:0x00ad, B:44:0x00b7, B:46:0x00c3, B:47:0x00ca, B:49:0x00da, B:24:0x0044), top: B:73:0x0044 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:52:0x00fa A[Catch: all -> 0x0014, IOException -> 0x00a9, PHI: r13
          0x00fa: PHI (r13v7 Qj.h) = (r13v5 Qj.h), (r13v16 Qj.h) binds: [B:50:0x00f7, B:20:0x0035] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {IOException -> 0x00a9, blocks: (B:52:0x00fa, B:53:0x0105, B:26:0x004c, B:29:0x0053, B:42:0x00ad, B:44:0x00b7, B:46:0x00c3, B:47:0x00ca, B:49:0x00da, B:24:0x0044), top: B:73:0x0044 }] */
        /* JADX WARN: Code duplicated, block: B:80:0x00ca A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00d8 -> B:53:0x0105). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f7 -> B:52:0x00fa). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 333
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.util.EmojiFileParser.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        EmojiFileParser emojiFileParser = new EmojiFileParser();
        INSTANCE = emojiFileParser;
        TAG = emojiFileParser.getClass().getSimpleName();
        isFileFormatValid = true;
        currentGroupName = "";
        currentSubGroupName = "";
        currentEmojiDataList = new ArrayList<>();
        groupNameToEmit = "";
        subGroupNameToEmit = "";
        emojiListToEmit = new ArrayList<>();
        valueToSkipTo = "";
        $stable = 8;
    }

    private EmojiFileParser() {
    }

    private final boolean emojiIsAVariation(String name) {
        List listA0 = A.a0(name, new String[]{":"}, 6);
        if (listA0.size() == 1) {
            return false;
        }
        return A.F((String) listA0.get(1), "skin tone", true);
    }

    private final EmojiWebData parseEmojiLine(String line) {
        String str;
        String str2;
        List listA0 = A.a0(line, new String[]{";"}, 6);
        String str3 = "";
        boolean zEmojiIsAVariation = false;
        if (listA0.size() == 2) {
            String strB = w.B("0x" + A.k0((String) listA0.get(0)).toString(), " ", " 0x");
            List listA1 = A.a0((String) listA0.get(1), new String[]{"#"}, 6);
            if (listA1.size() == 2) {
                String string = A.k0((String) listA1.get(0)).toString();
                String string2 = A.k0((String) listA1.get(1)).toString();
                zEmojiIsAVariation = emojiIsAVariation(string2);
                str3 = string2;
                str = string;
                str2 = strB;
            } else {
                str2 = strB;
                str = "";
            }
        } else {
            str = "";
            str2 = str;
        }
        return new EmojiWebData(str2, getEmojiStatusValue(str), currentGroupName + ", " + currentSubGroupName + ", " + str3, zEmojiIsAVariation, null, 16, null);
    }

    private final String parseFormatKey(String line) {
        List listA0 = A.a0(line, new String[]{":"}, 6);
        return listA0.size() == 2 ? A.k0((String) listA0.get(1)).toString() : "";
    }

    private final String parseGroupKey(String line) {
        List listA0 = A.a0(line, new String[]{":"}, 6);
        return listA0.size() == 2 ? A.k0((String) listA0.get(1)).toString() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parseLine(String line) throws IOException {
        if (line == null || line.length() == 0) {
            return;
        }
        String string = A.k0(line).toString();
        if (w.E(string, FORMAT_KEY, false)) {
            isFileFormatValid = l.c(parseFormatKey(string), FORMAT_VALUE);
            return;
        }
        if (w.E(string, GROUP_KEY, false)) {
            if (!isFileFormatValid) {
                throw new EmojiFileFormatInvalid("Emoji file format has changed");
            }
            if (currentSubGroupName.length() > 0) {
                groupNameToEmit = currentGroupName;
                subGroupNameToEmit = currentSubGroupName;
                emojiListToEmit.addAll(currentEmojiDataList);
                shouldEmit = true;
                currentEmojiDataList.clear();
            }
            currentSubGroupName = "";
            String groupKey = parseGroupKey(string);
            currentGroupName = groupKey;
            if (l.c(groupKey, "Component")) {
                valueToSkipTo = GROUP_KEY;
                return;
            }
            return;
        }
        if (w.E(string, SUB_GROUP_KEY, false)) {
            if (!isFileFormatValid) {
                throw new EmojiFileFormatInvalid("Emoji file format has changed");
            }
            if (currentSubGroupName.length() > 0) {
                groupNameToEmit = currentGroupName;
                subGroupNameToEmit = currentSubGroupName;
                emojiListToEmit.addAll(currentEmojiDataList);
                shouldEmit = true;
                currentEmojiDataList.clear();
            }
            currentSubGroupName = parseSubGroupKey(string);
            return;
        }
        if (w.E(string, EOF, false)) {
            isEOF = true;
            return;
        }
        if (!isFileFormatValid) {
            throw new EmojiFileFormatInvalid("Emoji file format has changed");
        }
        if (string.length() == 0 || w.E(string, "#", false)) {
            return;
        }
        EmojiWebData emojiLine = parseEmojiLine(string);
        if (emojiLine.isValid()) {
            if (!emojiLine.isVariation()) {
                currentEmojiDataList.add(emojiLine);
                return;
            }
            ArrayList<EmojiWebData> arrayList = currentEmojiDataList;
            EmojiWebData emojiWebData = arrayList.get(arrayList.size() - 1);
            l.f(emojiWebData, "get(...)");
            emojiWebData.getEmojiVariations().add(emojiLine);
        }
    }

    private final String parseSubGroupKey(String line) {
        List listA0 = A.a0(line, new String[]{":"}, 6);
        return listA0.size() == 2 ? A.k0((String) listA0.get(1)).toString() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetAllVariables() {
        isFileFormatValid = true;
        isEOF = false;
        currentGroupName = "";
        currentSubGroupName = "";
        currentEmojiDataList = new ArrayList<>();
        groupNameToEmit = "";
        subGroupNameToEmit = "";
        emojiListToEmit.clear();
        valueToSkipTo = "";
        shouldEmit = false;
    }

    private final boolean shouldWriteLine(String line) {
        if (w.E(line, FORMAT_KEY, false) || w.E(line, GROUP_KEY, false) || w.E(line, SUB_GROUP_KEY, false) || w.E(line, EOF, false)) {
            return true;
        }
        if (!w.E(line, "#", false) && line.length() > 0) {
            EmojiWebData emojiLine = parseEmojiLine(line);
            if (emojiLine.isValid() && !emojiLine.isVariation()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean skipUntilIsFound(String valueToSkipTo2, String line) {
        if (line == null || line.length() == 0) {
            return false;
        }
        return w.E(A.k0(line).toString(), valueToSkipTo2, false);
    }

    public final void extractMinimalInformationFromFile(Context context, BufferedReader bufferedReader) throws IOException {
        l.g(context, "context");
        l.g(bufferedReader, "bufferedReader");
        BufferedWriter bufferedWriter = new BufferedWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(context.getCacheDir(), "simpleEmojiFile.txt")), C1150b.f5517b), C.ROLE_FLAG_EASY_TO_READ));
        boolean z10 = false;
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null && A.k0(line).toString().length() > 0) {
                        line = A.k0(line).toString();
                        if (shouldWriteLine(line)) {
                            bufferedWriter.write(line + " \n");
                        }
                        if (w.E(line, EOF, false)) {
                            z10 = true;
                        }
                    }
                    if (line == null && z10) {
                        bufferedWriter.flush();
                        bufferedWriter.close();
                        return;
                    }
                } catch (IOException e10) {
                    e10.getMessage();
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    return;
                }
            } catch (Throwable th2) {
                bufferedWriter.flush();
                bufferedWriter.close();
                throw th2;
            }
        }
    }

    public final EmojiStatus getEmojiStatusValue(String status) {
        l.g(status, "status");
        if (status.equals("fully-qualified")) {
            return EmojiStatus.FULLY_QUALIFIED;
        }
        if (status.equals("minimally-qualified")) {
            return EmojiStatus.MINIMALLY_QUALIFIED;
        }
        return status.equals("unqualified") ? EmojiStatus.UNQUALIFIED : EmojiStatus.NONE;
    }

    public final InterfaceC1832g<EmojiWebResult> parseFile(BufferedReader bufferedReader, InputStreamReader inputStreamReader) {
        l.g(bufferedReader, "bufferedReader");
        l.g(inputStreamReader, "inputStreamReader");
        return new m0(new AnonymousClass1(bufferedReader, inputStreamReader, null));
    }
}
